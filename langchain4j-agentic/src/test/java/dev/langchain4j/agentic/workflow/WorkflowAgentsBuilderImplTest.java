package dev.langchain4j.agentic.workflow;

import static org.assertj.core.api.Assertions.assertThat;

import dev.langchain4j.agentic.UntypedAgent;
import dev.langchain4j.agentic.workflow.impl.WorkflowAgentsBuilderImpl;
import org.junit.jupiter.api.Test;

class WorkflowAgentsBuilderImplTest {

    @Test
    void provides_all_builders_for_untyped_agents() {
        WorkflowAgentsBuilder builder = WorkflowAgentsBuilderImpl.INSTANCE;

        SequentialAgentService.Builder<UntypedAgent> seqBuilder = builder.sequenceBuilder();
        ParallelAgentService.Builder<UntypedAgent> parBuilder = builder.parallelBuilder();
        LoopAgentService.Builder<UntypedAgent> loopBuilder = builder.loopBuilder();
        ConditionalAgentService.Builder<UntypedAgent> condBuilder = builder.conditionalBuilder();

        assertThat(seqBuilder).isNotNull();
        assertThat(parBuilder).isNotNull();
        assertThat(loopBuilder).isNotNull();
        assertThat(condBuilder).isNotNull();
    }

    @Test
    void provides_all_builders_for_typed_agents() {
        class MyAgent {}
        WorkflowAgentsBuilder builder = WorkflowAgentsBuilderImpl.INSTANCE;

        SequentialAgentService.Builder<MyAgent> seqBuilder = builder.sequenceBuilder(MyAgent.class);
        ParallelAgentService.Builder<MyAgent> parBuilder = builder.parallelBuilder(MyAgent.class);
        LoopAgentService.Builder<MyAgent> loopBuilder = builder.loopBuilder(MyAgent.class);
        ConditionalAgentService.Builder<MyAgent> condBuilder = builder.conditionalBuilder(MyAgent.class);

        assertThat(seqBuilder).isNotNull();
        assertThat(parBuilder).isNotNull();
        assertThat(loopBuilder).isNotNull();
        assertThat(condBuilder).isNotNull();
    }
}
