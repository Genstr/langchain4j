package dev.langchain4j.agentic;

import dev.langchain4j.agentic.workflow.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AgenticServicesUntypedBuilderTest {

    @Test
    @DisplayName("untyped sequentialAgentBuilder builds proxy")
    void untyped_sequential_build() {
        SequentialAgentService<UntypedAgent> builder = AgenticServices.sequentialAgentBuilder()
                .name("seq")
                .description("desc")
                .outputName("out");
        Object proxy = builder.build();
        assertThat(proxy).isNotNull();
    }

    @Test
    @DisplayName("untyped parallelAgentBuilder builds proxy")
    void untyped_parallel_build() {
        ParallelAgentService<UntypedAgent> builder = AgenticServices.parallelAgentBuilder()
                .name("par")
                .description("desc")
                .outputName("out");
        Object proxy = builder.build();
        assertThat(proxy).isNotNull();
    }

    @Test
    @DisplayName("untyped loopAgentBuilder builds proxy")
    void untyped_loop_build() {
        LoopAgentService<UntypedAgent> builder = AgenticServices.loopAgentBuilder()
                .name("loop")
                .description("desc")
                .outputName("out");
        Object proxy = builder.build();
        assertThat(proxy).isNotNull();
    }

    @Test
    @DisplayName("untyped conditionalAgentBuilder builds proxy")
    void untyped_conditional_build() {
        ConditionalAgentService<UntypedAgent> builder = AgenticServices.conditionalAgentBuilder()
                .name("cond")
                .description("desc")
                .outputName("out");
        Object proxy = builder.build();
        assertThat(proxy).isNotNull();
    }
}
