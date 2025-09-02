package dev.langchain4j.agentic.supervisor;

import static dev.langchain4j.agentic.supervisor.SupervisorAgentServiceImpl.SUPERVISOR_CONTEXT_KEY;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import dev.langchain4j.agentic.Agent;
import dev.langchain4j.agentic.internal.AgentSpecification;
import dev.langchain4j.agentic.internal.AgenticScopeOwner;
import dev.langchain4j.agentic.scope.AgenticScopeAccess;
import dev.langchain4j.agentic.scope.AgenticScopeRegistry;
import dev.langchain4j.agentic.scope.DefaultAgenticScope;
import dev.langchain4j.service.V;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

class SupervisorAgentServiceImplUnitTest {

    public static class FooAgent {
        @Agent(name = "foo", description = "Foo agent")
        public String doIt(@V("arg") String arg) {
            return "FOO-" + arg;
        }
    }

    @Test
    void builder_returns_proxy_with_expected_interfaces_and_context_is_injected() {
        // Build a supervisor with zero max invocations to avoid planner/model usage
        SupervisorAgent supervisor = SupervisorAgentService.Builder.create()
                .name("TestSupervisor")
                .outputName("out")
                .supervisorContext("CTX-VALUE")
                .contextGenerationStrategy(SupervisorContextStrategy.SUMMARIZATION)
                .maxAgentsInvocations(0)
                .build();

        // Verify proxy implements expected interfaces
        assertThat(supervisor)
                .isInstanceOf(SupervisorAgent.class)
                .isInstanceOf(AgentSpecification.class)
                .isInstanceOf(AgenticScopeOwner.class)
                .isInstanceOf(AgenticScopeAccess.class);

        // Call and verify supervisor context is written into scope by beforeCall hook
        var resultWithScope = supervisor.invokeWithAgenticScope("request-value");
        DefaultAgenticScope scope = (DefaultAgenticScope) resultWithScope.agenticScope();

        assertThat(scope.readState(SUPERVISOR_CONTEXT_KEY, "")).isEqualTo("CTX-VALUE");
        // With 0 iterations, result defaults to lastResponse which is empty string
        assertThat(resultWithScope.result()).isEmpty();
        // Output name was set; should be present in scope
        assertThat(scope.readState("out", "__missing__")).isEmpty();
    }

    @Test
    void when_planner_selects_unknown_agent_then_exception_is_thrown() {
        // Prepare builder with scope-dependent planner (any strategy != CHAT_MEMORY)
        var builder = SupervisorAgentService.Builder.create()
                .name("TestSupervisor")
                .outputName("SCOPE_ID")
                .contextGenerationStrategy(SupervisorContextStrategy.SUMMARIZATION)
                .requestGenerator(scope -> "some-request")
                .maxAgentsInvocations(1);

        SupervisorAgent supervisor = builder.build();

        // Pre-create a scope and inject a fake planner into it using the expected agent id
        AgenticScopeRegistry registry = new AgenticScopeRegistry("test-agent");
        DefaultAgenticScope scope = registry.createEphemeralAgenticScope();

        String agentId = "SCOPE_ID@Supervisor"; // must match SupervisorInvocationHandler.agentId()
        PlannerAgent fakePlanner = new PlannerAgent() {
            @Override
            public AgentInvocation plan(
                    Object userId, String agents, String request, String lastResponse, String supervisorContext) {
                AgentInvocation inv = new AgentInvocation();
                inv.setAgentName("missing-agent");
                Map<String, String> args = new HashMap<>();
                args.put("x", "y");
                inv.setArguments(args);
                return inv;
            }
        };
        scope.getOrCreateAgent(agentId, s -> fakePlanner);

        // Bind the supervisor to our scope and invoke
        SupervisorAgent scoped = (SupervisorAgent) ((AgenticScopeOwner) supervisor).withAgenticScope(scope);

        assertThatThrownBy(() -> scoped.invoke("anything"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("No agent found with name: missing-agent");
    }

    @Test
    void response_strategy_last_and_summary_are_applied() {
        // Define a simple sub-agent named 'foo' that echoes its input (use public static nested class)

        // We'll run two variants: LAST and SUMMARY
        for (SupervisorResponseStrategy strategy :
                new SupervisorResponseStrategy[] {SupervisorResponseStrategy.LAST, SupervisorResponseStrategy.SUMMARY
                }) {
            var builder = SupervisorAgentService.Builder.create()
                    .name("TestSupervisor")
                    .outputName("OUT")
                    .contextGenerationStrategy(SupervisorContextStrategy.SUMMARIZATION)
                    .subAgents(new FooAgent())
                    .requestGenerator(scope -> "ignored")
                    .responseStrategy(strategy)
                    .maxAgentsInvocations(2); // first: foo, second: done

            SupervisorAgent supervisor = builder.build();

            // Prepare scope and inject a stateful fake planner to control two steps
            AgenticScopeRegistry registry = new AgenticScopeRegistry("test-agent");
            DefaultAgenticScope scope = registry.createEphemeralAgenticScope();

            PlannerAgent statefulPlanner = new PlannerAgent() {
                int step = 0;

                @Override
                public AgentInvocation plan(
                        Object userId, String agents, String request, String lastResponse, String supervisorContext) {
                    AgentInvocation inv = new AgentInvocation();
                    if (step == 0) {
                        inv.setAgentName("foo");
                        Map<String, String> args = new HashMap<>();
                        args.put("arg", "BAR");
                        inv.setArguments(args);
                    } else {
                        inv.setAgentName("done");
                        Map<String, String> args = new HashMap<>();
                        args.put("response", "SUMMARY-VALUE");
                        inv.setArguments(args);
                    }
                    step++;
                    return inv;
                }
            };

            String agentId = "OUT@Supervisor";
            scope.getOrCreateAgent(agentId, s -> statefulPlanner);

            SupervisorAgent scoped = (SupervisorAgent) ((AgenticScopeOwner) supervisor).withAgenticScope(scope);
            String result = scoped.invoke("req");

            if (strategy == SupervisorResponseStrategy.LAST) {
                assertThat(result).isEqualTo("FOO-BAR");
            } else {
                assertThat(result).isEqualTo("SUMMARY-VALUE");
            }
        }
    }
}
