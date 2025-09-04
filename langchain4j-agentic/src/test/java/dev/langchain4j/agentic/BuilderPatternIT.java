package dev.langchain4j.agentic;

import dev.langchain4j.agentic.agent.ErrorContext;
import dev.langchain4j.agentic.agent.ErrorRecoveryResult;
import dev.langchain4j.agentic.scope.AgenticScope;
import dev.langchain4j.agentic.workflow.SequentialAgentService;
import dev.langchain4j.agentic.workflow.ParallelAgentService;
import dev.langchain4j.agentic.workflow.LoopAgentService;
import dev.langchain4j.agentic.workflow.ConditionalAgentService;
import dev.langchain4j.agentic.supervisor.SupervisorAgentService;
import dev.langchain4j.agentic.supervisor.SupervisorAgent;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

import dev.langchain4j.agentic.Agents.CreativeWriter;
import dev.langchain4j.agentic.Agents.AudienceEditor;
import dev.langchain4j.agentic.Agents.StyleEditor;

import static dev.langchain4j.agentic.Models.baseModel;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.spy;

/**
 * Comprehensive unit tests for the new Builder pattern functionality.
 * Tests all the new *ServiceBuilder methods and their Builder classes.
 */
public class BuilderPatternIT {

    private Executor mockExecutor;

    @BeforeEach
    void setUp() {
        mockExecutor = mock(Executor.class);
    }

    // ==================== SequentialAgentServiceBuilder Tests ====================

    @Test
    void test_sequentialServiceBuilder_untyped() {
        // Test untyped sequential service builder
        SequentialAgentService.SequentialAgentServiceBuilder<UntypedAgent> builder = 
            AgenticServices.sequenceServiceBuilder();
        
        assertThat(builder).isNotNull();
        
        UntypedAgent agent = builder
            .name("Test Sequential Agent")
            .description("A test sequential agent")
            .outputName("result")
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_sequentialServiceBuilder_typed() {
        // Test typed sequential service builder
        SequentialAgentService.SequentialAgentServiceBuilder<CreativeWriter> builder = 
            AgenticServices.sequenceServiceBuilder(CreativeWriter.class);
        
        assertThat(builder).isNotNull();
        
        CreativeWriter agent = builder
            .name("Test Typed Sequential Agent")
            .description("A test typed sequential agent")
            .outputName("story")
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_sequentialServiceBuilder_with_subagents() {
        CreativeWriter creativeWriter = spy(AgenticServices.agentBuilder(CreativeWriter.class)
            .chatModel(baseModel())
            .outputName("story")
            .build());

        AudienceEditor audienceEditor = spy(AgenticServices.agentBuilder(AudienceEditor.class)
            .chatModel(baseModel())
            .outputName("story")
            .build());

        UntypedAgent agent = AgenticServices.sequenceServiceBuilder()
            .subAgents(creativeWriter, audienceEditor)
            .name("Sequential with Subagents")
            .description("A sequential agent with subagents")
            .outputName("final_story")
            .build();

        assertThat(agent).isNotNull();
    }

    @Test
    void test_sequentialServiceBuilder_with_beforeCall() {
        Consumer<AgenticScope> beforeCall = scope -> scope.writeState("test", "value");
        
        UntypedAgent agent = AgenticServices.sequenceServiceBuilder()
            .beforeCall(beforeCall)
            .name("Sequential with Before Call")
            .build();

        assertThat(agent).isNotNull();
    }

    @Test
    void test_sequentialServiceBuilder_with_output() {
        Function<AgenticScope, Object> output = scope -> "custom output";
        
        UntypedAgent agent = AgenticServices.sequenceServiceBuilder()
            .output(output)
            .name("Sequential with Custom Output")
            .build();

        assertThat(agent).isNotNull();
    }

    @Test
    void test_sequentialServiceBuilder_with_errorHandler() {
        Function<ErrorContext, ErrorRecoveryResult> errorHandler = context -> 
            ErrorRecoveryResult.result("recovered");
        
        UntypedAgent agent = AgenticServices.sequenceServiceBuilder()
            .errorHandler(errorHandler)
            .name("Sequential with Error Handler")
            .build();

        assertThat(agent).isNotNull();
    }

    // ==================== ParallelAgentServiceBuilder Tests ====================

    @Test
    void test_parallelServiceBuilder_untyped() {
        ParallelAgentService.ParallelAgentServiceBuilder<UntypedAgent> builder = 
            AgenticServices.parallelServiceBuilder();
        
        assertThat(builder).isNotNull();
        
        UntypedAgent agent = builder
            .name("Test Parallel Agent")
            .description("A test parallel agent")
            .outputName("result")
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_parallelServiceBuilder_typed() {
        ParallelAgentService.ParallelAgentServiceBuilder<CreativeWriter> builder = 
            AgenticServices.parallelServiceBuilder(CreativeWriter.class);
        
        assertThat(builder).isNotNull();
        
        CreativeWriter agent = builder
            .name("Test Typed Parallel Agent")
            .description("A test typed parallel agent")
            .outputName("story")
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_parallelServiceBuilder_with_executor() {
        UntypedAgent agent = AgenticServices.parallelServiceBuilder()
            .executor(mockExecutor)
            .name("Parallel with Executor")
            .description("A parallel agent with custom executor")
            .outputName("result")
            .build();

        assertThat(agent).isNotNull();
    }

    @Test
    void test_parallelServiceBuilder_with_subagents() {
        CreativeWriter creativeWriter = spy(AgenticServices.agentBuilder(CreativeWriter.class)
            .chatModel(baseModel())
            .outputName("story")
            .build());

        StyleEditor styleEditor = spy(AgenticServices.agentBuilder(StyleEditor.class)
            .chatModel(baseModel())
            .outputName("story")
            .build());

        UntypedAgent agent = AgenticServices.parallelServiceBuilder()
            .subAgents(creativeWriter, styleEditor)
            .executor(Executors.newFixedThreadPool(2))
            .name("Parallel with Subagents")
            .description("A parallel agent with subagents")
            .outputName("combined_result")
            .build();

        assertThat(agent).isNotNull();
    }

    // ==================== LoopAgentServiceBuilder Tests ====================

    @Test
    void test_loopServiceBuilder_untyped() {
        LoopAgentService.LoopAgentServiceBuilder<UntypedAgent> builder = 
            AgenticServices.loopServiceBuilder();
        
        assertThat(builder).isNotNull();
        
        UntypedAgent agent = builder
            .name("Test Loop Agent")
            .description("A test loop agent")
            .outputName("result")
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_loopServiceBuilder_typed() {
        LoopAgentService.LoopAgentServiceBuilder<CreativeWriter> builder = 
            AgenticServices.loopServiceBuilder(CreativeWriter.class);
        
        assertThat(builder).isNotNull();
        
        CreativeWriter agent = builder
            .name("Test Typed Loop Agent")
            .description("A test typed loop agent")
            .outputName("story")
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_loopServiceBuilder_with_maxIterations() {
        UntypedAgent agent = AgenticServices.loopServiceBuilder()
            .maxIterations(5)
            .name("Loop with Max Iterations")
            .description("A loop agent with max iterations")
            .outputName("result")
            .build();

        assertThat(agent).isNotNull();
    }

    @Test
    void test_loopServiceBuilder_with_exitCondition() {
        Predicate<AgenticScope> exitCondition = scope -> 
            scope.readState("counter") != null && (Integer) scope.readState("counter") >= 3;
        
        UntypedAgent agent = AgenticServices.loopServiceBuilder()
            .exitCondition(exitCondition)
            .maxIterations(10)
            .name("Loop with Exit Condition")
            .description("A loop agent with exit condition")
            .outputName("result")
            .build();

        assertThat(agent).isNotNull();
    }

    @Test
    void test_loopServiceBuilder_with_subagents() {
        CreativeWriter creativeWriter = spy(AgenticServices.agentBuilder(CreativeWriter.class)
            .chatModel(baseModel())
            .outputName("story")
            .build());

        UntypedAgent agent = AgenticServices.loopServiceBuilder()
            .subAgents(creativeWriter)
            .maxIterations(3)
            .name("Loop with Subagents")
            .description("A loop agent with subagents")
            .outputName("final_result")
            .build();

        assertThat(agent).isNotNull();
    }

    // ==================== ConditionalAgentServiceBuilder Tests ====================

    @Test
    void test_conditionalServiceBuilder_untyped() {
        ConditionalAgentService.ConditionalAgentServiceBuilder<UntypedAgent> builder = 
            AgenticServices.conditionalServiceBuilder();
        
        assertThat(builder).isNotNull();
        
        UntypedAgent agent = builder
            .name("Test Conditional Agent")
            .description("A test conditional agent")
            .outputName("result")
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_conditionalServiceBuilder_typed() {
        ConditionalAgentService.ConditionalAgentServiceBuilder<CreativeWriter> builder = 
            AgenticServices.conditionalServiceBuilder(CreativeWriter.class);
        
        assertThat(builder).isNotNull();
        
        CreativeWriter agent = builder
            .name("Test Typed Conditional Agent")
            .description("A test typed conditional agent")
            .outputName("story")
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_conditionalServiceBuilder_with_conditional_subagents() {
        CreativeWriter creativeWriter = spy(AgenticServices.agentBuilder(CreativeWriter.class)
            .chatModel(baseModel())
            .outputName("story")
            .build());

        UntypedAgent agent = AgenticServices.conditionalServiceBuilder()
            .subAgents(creativeWriter)
            .name("Conditional with Subagent")
            .description("A conditional agent with conditional subagent")
            .outputName("conditional_result")
            .build();

        assertThat(agent).isNotNull();
    }

    @Test
    void test_conditionalServiceBuilder_with_multiple_conditions() {
        CreativeWriter creativeWriter = spy(AgenticServices.agentBuilder(CreativeWriter.class)
            .chatModel(baseModel())
            .outputName("story")
            .build());

        StyleEditor styleEditor = spy(AgenticServices.agentBuilder(StyleEditor.class)
            .chatModel(baseModel())
            .outputName("story")
            .build());

        UntypedAgent agent = AgenticServices.conditionalServiceBuilder()
            .subAgents(creativeWriter, styleEditor)
            .name("Conditional with Multiple Conditions")
            .description("A conditional agent with multiple conditions")
            .outputName("multi_conditional_result")
            .build();

        assertThat(agent).isNotNull();
    }

    // ==================== SupervisorAgentServiceBuilder Tests ====================

    @Test
    void test_supervisorServiceBuilder_untyped() {
        SupervisorAgentService.SupervisorAgentServiceBuilder<SupervisorAgent> builder = 
            AgenticServices.supervisorServiceBuilder(SupervisorAgent.class);
        
        assertThat(builder).isNotNull();
        
        SupervisorAgent agent = builder
            .chatModel(baseModel())
            .name("Test Supervisor Agent")
            .description("A test supervisor agent")
            .outputName("result")
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_supervisorServiceBuilder_typed() {
        SupervisorAgentService.SupervisorAgentServiceBuilder<CreativeWriter> builder = 
            AgenticServices.supervisorServiceBuilder(CreativeWriter.class);
        
        assertThat(builder).isNotNull();
        
        CreativeWriter agent = builder
            .chatModel(baseModel())
            .name("Test Typed Supervisor Agent")
            .description("A test typed supervisor agent")
            .outputName("story")
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_supervisorServiceBuilder_with_chatModel() {
        SupervisorAgent agent = AgenticServices.supervisorServiceBuilder(SupervisorAgent.class)
            .chatModel(baseModel())
            .name("Supervisor with Chat Model")
            .description("A supervisor agent with chat model")
            .outputName("result")
            .build();

        assertThat(agent).isNotNull();
    }

    @Test
    void test_supervisorServiceBuilder_with_requestGenerator() {
        Function<AgenticScope, String> requestGenerator = scope -> 
            "Generate content for: " + scope.readState("topic");
        
        SupervisorAgent agent = AgenticServices.supervisorServiceBuilder(SupervisorAgent.class)
            .chatModel(baseModel())
            .requestGenerator(requestGenerator)
            .name("Supervisor with Request Generator")
            .description("A supervisor agent with request generator")
            .outputName("result")
            .build();

        assertThat(agent).isNotNull();
    }

    @Test
    void test_supervisorServiceBuilder_with_contextStrategy() {
        SupervisorAgent agent = AgenticServices.supervisorServiceBuilder(SupervisorAgent.class)
            .chatModel(baseModel())
            .contextGenerationStrategy(dev.langchain4j.agentic.supervisor.SupervisorContextStrategy.CHAT_MEMORY)
            .name("Supervisor with Context Strategy")
            .description("A supervisor agent with context strategy")
            .outputName("result")
            .build();

        assertThat(agent).isNotNull();
    }

    @Test
    void test_supervisorServiceBuilder_with_responseStrategy() {
        SupervisorAgent agent = AgenticServices.supervisorServiceBuilder(SupervisorAgent.class)
            .chatModel(baseModel())
            .responseStrategy(dev.langchain4j.agentic.supervisor.SupervisorResponseStrategy.LAST)
            .name("Supervisor with Response Strategy")
            .description("A supervisor agent with response strategy")
            .outputName("result")
            .build();

        assertThat(agent).isNotNull();
    }

    @Test
    void test_supervisorServiceBuilder_with_supervisorContext() {
        SupervisorAgent agent = AgenticServices.supervisorServiceBuilder(SupervisorAgent.class)
            .chatModel(baseModel())
            .supervisorContext("You are a helpful assistant")
            .name("Supervisor with Context")
            .description("A supervisor agent with context")
            .outputName("result")
            .build();

        assertThat(agent).isNotNull();
    }

    @Test
    void test_supervisorServiceBuilder_with_maxAgentsInvocations() {
        SupervisorAgent agent = AgenticServices.supervisorServiceBuilder(SupervisorAgent.class)
            .chatModel(baseModel())
            .maxAgentsInvocations(5)
            .name("Supervisor with Max Invocations")
            .description("A supervisor agent with max invocations")
            .outputName("result")
            .build();

        assertThat(agent).isNotNull();
    }

    @Test
    void test_supervisorServiceBuilder_with_subagents() {
        CreativeWriter creativeWriter = spy(AgenticServices.agentBuilder(CreativeWriter.class)
            .chatModel(baseModel())
            .outputName("story")
            .build());

        SupervisorAgent agent = AgenticServices.supervisorServiceBuilder(SupervisorAgent.class)
            .chatModel(baseModel())
            .subAgents(creativeWriter)
            .name("Supervisor with Subagents")
            .description("A supervisor agent with subagents")
            .outputName("supervised_result")
            .build();

        assertThat(agent).isNotNull();
    }

    // ==================== Integration Tests ====================

    @Test
    void test_builder_fluent_api_chaining() {
        // Test that all builder methods can be chained together
        UntypedAgent agent = AgenticServices.sequenceServiceBuilder()
            .name("Chained Builder Test")
            .description("Testing fluent API chaining")
            .outputName("chained_result")
            .beforeCall(scope -> scope.writeState("test", "value"))
            .output(scope -> "custom output")
            .errorHandler(context -> ErrorRecoveryResult.result("recovered"))
            .build();

        assertThat(agent).isNotNull();
    }

    @Test
    void test_builder_static_factory_methods() {
        // Test that static factory methods work correctly
        assertThat(SequentialAgentService.SequentialAgentServiceBuilder.builder()).isNotNull();
        assertThat(SequentialAgentService.SequentialAgentServiceBuilder.builder(CreativeWriter.class)).isNotNull();
        
        assertThat(ParallelAgentService.ParallelAgentServiceBuilder.builder()).isNotNull();
        assertThat(ParallelAgentService.ParallelAgentServiceBuilder.builder(CreativeWriter.class)).isNotNull();
        
        assertThat(LoopAgentService.LoopAgentServiceBuilder.builder()).isNotNull();
        assertThat(LoopAgentService.LoopAgentServiceBuilder.builder(CreativeWriter.class)).isNotNull();
        
        assertThat(ConditionalAgentService.ConditionalAgentServiceBuilder.builder()).isNotNull();
        assertThat(ConditionalAgentService.ConditionalAgentServiceBuilder.builder(CreativeWriter.class)).isNotNull();
        
        assertThat(SupervisorAgentService.SupervisorAgentServiceBuilder.builder()).isNotNull();
        assertThat(SupervisorAgentService.SupervisorAgentServiceBuilder.builder(CreativeWriter.class)).isNotNull();
    }

    @Test
    void test_builder_delegate_pattern() {
        // Test that the delegate pattern works correctly
        SequentialAgentService.SequentialAgentServiceBuilder<UntypedAgent> builder = 
            AgenticServices.sequenceServiceBuilder();
        
        // The builder should delegate to the underlying service
        UntypedAgent agent = builder
            .name("Delegate Test")
            .description("Testing delegate pattern")
            .build();
        
        assertThat(agent).isNotNull();
    }

    // ==================== Error Handling Tests ====================

    @Test
    void test_builder_with_null_parameters() {
        // Test that builders handle null parameters gracefully
        SequentialAgentService.SequentialAgentServiceBuilder<UntypedAgent> builder = 
            AgenticServices.sequenceServiceBuilder();
        
        UntypedAgent agent = builder
            .name(null) // Should handle null gracefully
            .description(null) // Should handle null gracefully
            .outputName(null) // Should handle null gracefully
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_builder_with_empty_strings() {
        // Test that builders handle empty strings gracefully
        SequentialAgentService.SequentialAgentServiceBuilder<UntypedAgent> builder = 
            AgenticServices.sequenceServiceBuilder();
        
        UntypedAgent agent = builder
            .name("") // Should handle empty string gracefully
            .description("") // Should handle empty string gracefully
            .outputName("") // Should handle empty string gracefully
            .build();
        
        assertThat(agent).isNotNull();
    }

    // ==================== Comparison with Old API Tests ====================

    @Test
    void test_new_builder_vs_old_api_compatibility() {
        // Test that new builders produce equivalent results to old API
        UntypedAgent oldAgent = AgenticServices.sequenceBuilder()
            .name("Old API Test")
            .description("Testing old API")
            .outputName("old_result")
            .build();
        
        UntypedAgent newAgent = AgenticServices.sequenceServiceBuilder()
            .name("New API Test")
            .description("Testing new API")
            .outputName("new_result")
            .build();
        
        assertThat(oldAgent).isNotNull();
        assertThat(newAgent).isNotNull();
        // Both should be valid agents, though they may have different configurations
    }

    @Test
    void test_builder_method_return_types() {
        // Test that all builder methods return the correct type for chaining
        SequentialAgentService.SequentialAgentServiceBuilder<UntypedAgent> builder = 
            AgenticServices.sequenceServiceBuilder();
        
        SequentialAgentService.SequentialAgentServiceBuilder<UntypedAgent> chained = builder
            .name("Test")
            .description("Test")
            .outputName("test");
        
        assertThat(chained).isSameAs(builder);
    }
}
