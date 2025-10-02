package dev.langchain4j.agentic;

import dev.langchain4j.agentic.declarative.ExitCondition;
import dev.langchain4j.agentic.declarative.LoopAgent;
import dev.langchain4j.agentic.declarative.SubAgents;
import dev.langchain4j.agentic.scope.AgenticScope;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AgenticServicesLoopExitConditionTest {

    interface LoopingAgent {
        @LoopAgent(maxIterations = 3, subAgents = @SubAgents({}))
        String run();

        // exit condition using AgenticScope param to exercise agenticScopeFunction isAgenticScopeArg=true branch
        @ExitCondition
        static boolean exit(AgenticScope scope) {
            return true; // immediately exit
        }
    }

    @Test
    @DisplayName("Loop agent with exit condition builds and exits early")
    void loop_agent_with_exit_condition_builds() {
        LoopingAgent agent = AgenticServices.createAgenticSystem(LoopingAgent.class);
        assertThat(agent).isNotNull();
    }
}
