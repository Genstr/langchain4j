package dev.langchain4j.agentic;

import dev.langchain4j.agentic.workflow.*;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AgenticServicesBuilderNamingTest {

    @Test
    void sequential_builder_new_and_old_return_same_type() {
        SequentialAgentService<UntypedAgent> newer = AgenticServices.sequentialAgentBuilder();
        SequentialAgentService<UntypedAgent> older = AgenticServices.sequenceBuilder();
        assertThat(newer).isNotNull();
        assertThat(older).isNotNull();
        assertThat(newer.getClass()).isEqualTo(older.getClass());
    }

    @Test
    void parallel_builder_new_and_old_return_same_type() {
        ParallelAgentService<UntypedAgent> newer = AgenticServices.parallelAgentBuilder();
        ParallelAgentService<UntypedAgent> older = AgenticServices.parallelBuilder();
        assertThat(newer).isNotNull();
        assertThat(older).isNotNull();
        assertThat(newer.getClass()).isEqualTo(older.getClass());
    }

    @Test
    void loop_builder_new_and_old_return_same_type() {
        LoopAgentService<UntypedAgent> newer = AgenticServices.loopAgentBuilder();
        LoopAgentService<UntypedAgent> older = AgenticServices.loopBuilder();
        assertThat(newer).isNotNull();
        assertThat(older).isNotNull();
        assertThat(newer.getClass()).isEqualTo(older.getClass());
    }

    @Test
    void conditional_builder_new_and_old_return_same_type() {
        ConditionalAgentService<UntypedAgent> newer = AgenticServices.conditionalAgentBuilder();
        ConditionalAgentService<UntypedAgent> older = AgenticServices.conditionalBuilder();
        assertThat(newer).isNotNull();
        assertThat(older).isNotNull();
        assertThat(newer.getClass()).isEqualTo(older.getClass());
    }
}

