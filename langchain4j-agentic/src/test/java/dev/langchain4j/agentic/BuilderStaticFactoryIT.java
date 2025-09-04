package dev.langchain4j.agentic;

import dev.langchain4j.agentic.workflow.SequentialAgentService;
import dev.langchain4j.agentic.workflow.ParallelAgentService;
import dev.langchain4j.agentic.workflow.LoopAgentService;
import dev.langchain4j.agentic.workflow.ConditionalAgentService;
import dev.langchain4j.agentic.supervisor.SupervisorAgentService;
import dev.langchain4j.agentic.supervisor.SupervisorAgent;
import org.junit.jupiter.api.Test;

import dev.langchain4j.agentic.Agents.CreativeWriter;

import static org.assertj.core.api.Assertions.assertThat;
import static dev.langchain4j.agentic.Models.baseModel;

/**
 * Tests for the static factory methods in the Builder classes.
 * These tests verify that the static factory methods work correctly.
 */
public class BuilderStaticFactoryIT {

    // ==================== SequentialAgentServiceBuilder Static Factory Tests ====================

    @Test
    void test_sequentialAgentServiceBuilder_static_factory_untyped() {
        SequentialAgentService.SequentialAgentServiceBuilder<UntypedAgent> builder = 
            SequentialAgentService.SequentialAgentServiceBuilder.builder();
        
        assertThat(builder).isNotNull();
        
        UntypedAgent agent = builder
            .name("Static Factory Sequential Test")
            .description("Testing static factory method")
            .outputName("static_result")
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_sequentialAgentServiceBuilder_static_factory_typed() {
        SequentialAgentService.SequentialAgentServiceBuilder<CreativeWriter> builder = 
            SequentialAgentService.SequentialAgentServiceBuilder.builder(CreativeWriter.class);
        
        assertThat(builder).isNotNull();
        
        CreativeWriter agent = builder
            .name("Static Factory Typed Sequential Test")
            .description("Testing static factory method with type")
            .outputName("static_story")
            .build();
        
        assertThat(agent).isNotNull();
    }

    // ==================== ParallelAgentServiceBuilder Static Factory Tests ====================

    @Test
    void test_parallelAgentServiceBuilder_static_factory_untyped() {
        ParallelAgentService.ParallelAgentServiceBuilder<UntypedAgent> builder = 
            ParallelAgentService.ParallelAgentServiceBuilder.builder();
        
        assertThat(builder).isNotNull();
        
        UntypedAgent agent = builder
            .name("Static Factory Parallel Test")
            .description("Testing static factory method")
            .outputName("static_result")
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_parallelAgentServiceBuilder_static_factory_typed() {
        ParallelAgentService.ParallelAgentServiceBuilder<CreativeWriter> builder = 
            ParallelAgentService.ParallelAgentServiceBuilder.builder(CreativeWriter.class);
        
        assertThat(builder).isNotNull();
        
        CreativeWriter agent = builder
            .name("Static Factory Typed Parallel Test")
            .description("Testing static factory method with type")
            .outputName("static_story")
            .build();
        
        assertThat(agent).isNotNull();
    }

    // ==================== LoopAgentServiceBuilder Static Factory Tests ====================

    @Test
    void test_loopAgentServiceBuilder_static_factory_untyped() {
        LoopAgentService.LoopAgentServiceBuilder<UntypedAgent> builder = 
            LoopAgentService.LoopAgentServiceBuilder.builder();
        
        assertThat(builder).isNotNull();
        
        UntypedAgent agent = builder
            .name("Static Factory Loop Test")
            .description("Testing static factory method")
            .outputName("static_result")
            .maxIterations(3)
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_loopAgentServiceBuilder_static_factory_typed() {
        LoopAgentService.LoopAgentServiceBuilder<CreativeWriter> builder = 
            LoopAgentService.LoopAgentServiceBuilder.builder(CreativeWriter.class);
        
        assertThat(builder).isNotNull();
        
        CreativeWriter agent = builder
            .name("Static Factory Typed Loop Test")
            .description("Testing static factory method with type")
            .outputName("static_story")
            .maxIterations(3)
            .build();
        
        assertThat(agent).isNotNull();
    }

    // ==================== ConditionalAgentServiceBuilder Static Factory Tests ====================

    @Test
    void test_conditionalAgentServiceBuilder_static_factory_untyped() {
        ConditionalAgentService.ConditionalAgentServiceBuilder<UntypedAgent> builder = 
            ConditionalAgentService.ConditionalAgentServiceBuilder.builder();
        
        assertThat(builder).isNotNull();
        
        UntypedAgent agent = builder
            .name("Static Factory Conditional Test")
            .description("Testing static factory method")
            .outputName("static_result")
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_conditionalAgentServiceBuilder_static_factory_typed() {
        ConditionalAgentService.ConditionalAgentServiceBuilder<CreativeWriter> builder = 
            ConditionalAgentService.ConditionalAgentServiceBuilder.builder(CreativeWriter.class);
        
        assertThat(builder).isNotNull();
        
        CreativeWriter agent = builder
            .name("Static Factory Typed Conditional Test")
            .description("Testing static factory method with type")
            .outputName("static_story")
            .build();
        
        assertThat(agent).isNotNull();
    }

    // ==================== SupervisorAgentServiceBuilder Static Factory Tests ====================

    @Test
    void test_supervisorAgentServiceBuilder_static_factory_untyped() {
        SupervisorAgentService.SupervisorAgentServiceBuilder<SupervisorAgent> builder = 
            SupervisorAgentService.SupervisorAgentServiceBuilder.builder(SupervisorAgent.class);
        
        assertThat(builder).isNotNull();
        
        SupervisorAgent agent = builder
            .chatModel(baseModel())
            .name("Static Factory Supervisor Test")
            .description("Testing static factory method")
            .outputName("static_result")
            .build();
        
        assertThat(agent).isNotNull();
    }

    @Test
    void test_supervisorAgentServiceBuilder_static_factory_typed() {
        SupervisorAgentService.SupervisorAgentServiceBuilder<CreativeWriter> builder = 
            SupervisorAgentService.SupervisorAgentServiceBuilder.builder(CreativeWriter.class);
        
        assertThat(builder).isNotNull();
        
        CreativeWriter agent = builder
            .chatModel(baseModel())
            .name("Static Factory Typed Supervisor Test")
            .description("Testing static factory method with type")
            .outputName("static_story")
            .build();
        
        assertThat(agent).isNotNull();
    }

    // ==================== Comparison Tests ====================

    @Test
    void test_static_factory_vs_agentic_services_equivalence() {
        // Test that static factory methods produce equivalent results to AgenticServices methods
        
        // Using AgenticServices method
        SequentialAgentService.SequentialAgentServiceBuilder<UntypedAgent> agenticBuilder = 
            AgenticServices.sequenceServiceBuilder();
        
        // Using static factory method
        SequentialAgentService.SequentialAgentServiceBuilder<UntypedAgent> staticBuilder = 
            SequentialAgentService.SequentialAgentServiceBuilder.builder();
        
        assertThat(agenticBuilder).isNotNull();
        assertThat(staticBuilder).isNotNull();
        
        // Both should produce valid agents
        UntypedAgent agenticAgent = agenticBuilder
            .name("Equivalence Test")
            .description("Testing equivalence")
            .outputName("result")
            .build();
        
        UntypedAgent staticAgent = staticBuilder
            .name("Equivalence Test")
            .description("Testing equivalence")
            .outputName("result")
            .build();
        
        assertThat(agenticAgent).isNotNull();
        assertThat(staticAgent).isNotNull();
    }

    @Test
    void test_static_factory_type_safety() {
        // Test that static factory methods maintain type safety
        
        SequentialAgentService.SequentialAgentServiceBuilder<CreativeWriter> builder = 
            SequentialAgentService.SequentialAgentServiceBuilder.builder(CreativeWriter.class);
        
        CreativeWriter agent = builder
            .name("Type Safety Test")
            .description("Testing type safety")
            .outputName("story")
            .build();
        
        assertThat(agent).isNotNull();
        assertThat(agent).isInstanceOf(CreativeWriter.class);
    }

    @Test
    void test_static_factory_fluent_chaining() {
        // Test that static factory methods support fluent chaining
        
        SequentialAgentService.SequentialAgentServiceBuilder<UntypedAgent> builder = 
            SequentialAgentService.SequentialAgentServiceBuilder.builder();
        
        SequentialAgentService.SequentialAgentServiceBuilder<UntypedAgent> chained = builder
            .name("Chained Test")
            .description("Testing fluent chaining")
            .outputName("chained_result");
        
        assertThat(chained).isSameAs(builder);
        
        UntypedAgent agent = chained.build();
        assertThat(agent).isNotNull();
    }

    @Test
    void test_static_factory_with_all_builder_types() {
        // Test all static factory methods in one test
        
        // Sequential
        assertThat(SequentialAgentService.SequentialAgentServiceBuilder.builder()).isNotNull();
        assertThat(SequentialAgentService.SequentialAgentServiceBuilder.builder(CreativeWriter.class)).isNotNull();
        
        // Parallel
        assertThat(ParallelAgentService.ParallelAgentServiceBuilder.builder()).isNotNull();
        assertThat(ParallelAgentService.ParallelAgentServiceBuilder.builder(CreativeWriter.class)).isNotNull();
        
        // Loop
        assertThat(LoopAgentService.LoopAgentServiceBuilder.builder()).isNotNull();
        assertThat(LoopAgentService.LoopAgentServiceBuilder.builder(CreativeWriter.class)).isNotNull();
        
        // Conditional
        assertThat(ConditionalAgentService.ConditionalAgentServiceBuilder.builder()).isNotNull();
        assertThat(ConditionalAgentService.ConditionalAgentServiceBuilder.builder(CreativeWriter.class)).isNotNull();
        
        // Supervisor
        assertThat(SupervisorAgentService.SupervisorAgentServiceBuilder.builder()).isNotNull();
        assertThat(SupervisorAgentService.SupervisorAgentServiceBuilder.builder(CreativeWriter.class)).isNotNull();
    }
}
