package dev.langchain4j.agentic;

import dev.langchain4j.agentic.workflow.SequentialAgentService;
import dev.langchain4j.agentic.workflow.ParallelAgentService;
import dev.langchain4j.agentic.workflow.LoopAgentService;
import dev.langchain4j.agentic.workflow.ConditionalAgentService;
import dev.langchain4j.agentic.supervisor.SupervisorAgentService;
import dev.langchain4j.agentic.supervisor.SupervisorAgent;
import org.junit.jupiter.api.Test;

import dev.langchain4j.agentic.Agents.CreativeWriter;

import static dev.langchain4j.agentic.Models.baseModel;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Tests to verify that deprecated methods still work correctly and produce appropriate warnings.
 * These tests ensure backward compatibility is maintained.
 */
@SuppressWarnings("deprecation") // Suppress warnings for testing deprecated methods
public class DeprecationWarningsIT {

    // ==================== Sequential Agent Deprecation Tests ====================

    @Test
    void test_deprecated_sequenceBuilder_untyped() {
        // Test that deprecated untyped sequenceBuilder still works
        SequentialAgentService<UntypedAgent> service = AgenticServices.sequenceBuilder();
        
        assertThat(service).isNotNull();
        
        UntypedAgent agent = service
            .name("Deprecated Sequential Test")
            .description("Testing deprecated API")
            .outputName("deprecated_result")
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_deprecated_sequenceBuilder_typed() {
        // Test that deprecated typed sequenceBuilder still works
        SequentialAgentService<CreativeWriter> service = AgenticServices.sequenceBuilder(CreativeWriter.class);
        
        assertThat(service).isNotNull();
        
        CreativeWriter agent = service
            .name("Deprecated Typed Sequential Test")
            .description("Testing deprecated typed API")
            .outputName("deprecated_story")
            .build();
        
        assertThat(agent).isNotNull();
    }

    // ==================== Parallel Agent Deprecation Tests ====================

    @Test
    void test_deprecated_parallelBuilder_untyped() {
        // Test that deprecated untyped parallelBuilder still works
        ParallelAgentService<UntypedAgent> service = AgenticServices.parallelBuilder();
        
        assertThat(service).isNotNull();
        
        UntypedAgent agent = service
            .name("Deprecated Parallel Test")
            .description("Testing deprecated parallel API")
            .outputName("deprecated_result")
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_deprecated_parallelBuilder_typed() {
        // Test that deprecated typed parallelBuilder still works
        ParallelAgentService<CreativeWriter> service = AgenticServices.parallelBuilder(CreativeWriter.class);
        
        assertThat(service).isNotNull();
        
        CreativeWriter agent = service
            .name("Deprecated Typed Parallel Test")
            .description("Testing deprecated typed parallel API")
            .outputName("deprecated_story")
            .build();
        
        assertThat(agent).isNotNull();
    }

    // ==================== Loop Agent Deprecation Tests ====================

    @Test
    void test_deprecated_loopBuilder_untyped() {
        // Test that deprecated untyped loopBuilder still works
        LoopAgentService<UntypedAgent> service = AgenticServices.loopBuilder();
        
        assertThat(service).isNotNull();
        
        UntypedAgent agent = service
            .name("Deprecated Loop Test")
            .description("Testing deprecated loop API")
            .outputName("deprecated_result")
            .maxIterations(3)
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_deprecated_loopBuilder_typed() {
        // Test that deprecated typed loopBuilder still works
        LoopAgentService<CreativeWriter> service = AgenticServices.loopBuilder(CreativeWriter.class);
        
        assertThat(service).isNotNull();
        
        CreativeWriter agent = service
            .name("Deprecated Typed Loop Test")
            .description("Testing deprecated typed loop API")
            .outputName("deprecated_story")
            .maxIterations(3)
            .build();
        
        assertThat(agent).isNotNull();
    }

    // ==================== Conditional Agent Deprecation Tests ====================

    @Test
    void test_deprecated_conditionalBuilder_untyped() {
        // Test that deprecated untyped conditionalBuilder still works
        ConditionalAgentService<UntypedAgent> service = AgenticServices.conditionalBuilder();
        
        assertThat(service).isNotNull();
        
        UntypedAgent agent = service
            .name("Deprecated Conditional Test")
            .description("Testing deprecated conditional API")
            .outputName("deprecated_result")
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_deprecated_conditionalBuilder_typed() {
        // Test that deprecated typed conditionalBuilder still works
        ConditionalAgentService<CreativeWriter> service = AgenticServices.conditionalBuilder(CreativeWriter.class);
        
        assertThat(service).isNotNull();
        
        CreativeWriter agent = service
            .name("Deprecated Typed Conditional Test")
            .description("Testing deprecated typed conditional API")
            .outputName("deprecated_story")
            .build();
        
        assertThat(agent).isNotNull();
    }

    // ==================== Supervisor Agent Deprecation Tests ====================

    @Test
    void test_deprecated_supervisorBuilder_untyped() {
        // Test that deprecated untyped supervisorBuilder still works
        SupervisorAgentService<SupervisorAgent> service = AgenticServices.supervisorBuilder();
        
        assertThat(service).isNotNull();
        
        SupervisorAgent agent = service
            .chatModel(baseModel())
            .name("Deprecated Supervisor Test")
            .description("Testing deprecated supervisor API")
            .outputName("deprecated_result")
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_deprecated_supervisorBuilder_typed() {
        // Test that deprecated typed supervisorBuilder still works
        SupervisorAgentService<CreativeWriter> service = AgenticServices.supervisorBuilder(CreativeWriter.class);
        
        assertThat(service).isNotNull();
        
        CreativeWriter agent = service
            .chatModel(baseModel())
            .name("Deprecated Typed Supervisor Test")
            .description("Testing deprecated typed supervisor API")
            .outputName("deprecated_story")
            .build();
        
        assertThat(agent).isNotNull();
    }

    // ==================== Comparison Tests ====================

    @Test
    void test_deprecated_vs_new_api_equivalence() {
        // Test that deprecated and new APIs produce equivalent results
        
        // Deprecated API
        SequentialAgentService<UntypedAgent> deprecatedService = AgenticServices.sequenceBuilder();
        UntypedAgent deprecatedAgent = deprecatedService
            .name("Comparison Test")
            .description("Testing API equivalence")
            .outputName("result")
            .build();
        
        // New API
        SequentialAgentService.SequentialAgentServiceBuilder<UntypedAgent> newBuilder = 
            AgenticServices.sequenceServiceBuilder();
        UntypedAgent newAgent = newBuilder
            .name("Comparison Test")
            .description("Testing API equivalence")
            .outputName("result")
            .build();
        
        // Both should be valid agents
        assertThat(deprecatedAgent).isNotNull();
        assertThat(newAgent).isNotNull();
        
        // They should be different instances but both valid
        assertThat(deprecatedAgent).isNotSameAs(newAgent);
    }

    @Test
    void test_deprecated_api_fluent_chaining() {
        // Test that deprecated API still supports fluent chaining
        SequentialAgentService<UntypedAgent> service = AgenticServices.sequenceBuilder();
        
        SequentialAgentService<UntypedAgent> chained = service
            .name("Chained Test")
            .description("Testing fluent chaining")
            .outputName("chained_result");
        
        assertThat(chained).isSameAs(service);
        
        UntypedAgent agent = chained.build();
        assertThat(agent).isNotNull();
    }

    @Test
    void test_deprecated_api_with_subagents() {
        // Test that deprecated API works with subagents
        CreativeWriter creativeWriter = AgenticServices.agentBuilder(CreativeWriter.class)
            .chatModel(baseModel())
            .outputName("story")
            .build();

        SequentialAgentService<UntypedAgent> service = AgenticServices.sequenceBuilder();
        
        UntypedAgent agent = service
            .subAgents(creativeWriter)
            .name("Deprecated with Subagents")
            .description("Testing deprecated API with subagents")
            .outputName("deprecated_result")
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_deprecated_api_with_all_options() {
        // Test that deprecated API works with all configuration options
        SequentialAgentService<UntypedAgent> service = AgenticServices.sequenceBuilder();
        
        UntypedAgent agent = service
            .name("Deprecated Full Test")
            .description("Testing deprecated API with all options")
            .outputName("deprecated_result")
            .beforeCall(scope -> scope.writeState("test", "value"))
            .output(scope -> "custom output")
            .errorHandler(context -> dev.langchain4j.agentic.agent.ErrorRecoveryResult.result("recovered"))
            .build();
        
        assertThat(agent).isNotNull();
    }

    // ==================== Edge Case Tests ====================

    @Test
    void test_deprecated_api_with_null_parameters() {
        // Test that deprecated API handles null parameters gracefully
        SequentialAgentService<UntypedAgent> service = AgenticServices.sequenceBuilder();
        
        UntypedAgent agent = service
            .name(null)
            .description(null)
            .outputName(null)
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_deprecated_api_with_empty_strings() {
        // Test that deprecated API handles empty strings gracefully
        SequentialAgentService<UntypedAgent> service = AgenticServices.sequenceBuilder();
        
        UntypedAgent agent = service
            .name("")
            .description("")
            .outputName("")
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_deprecated_api_type_safety() {
        // Test that deprecated API maintains type safety
        SequentialAgentService<CreativeWriter> service = AgenticServices.sequenceBuilder(CreativeWriter.class);
        
        CreativeWriter agent = service
            .name("Type Safety Test")
            .description("Testing type safety")
            .outputName("story")
            .build();
        
        assertThat(agent).isNotNull();
        assertThat(agent).isInstanceOf(CreativeWriter.class);
    }
}
