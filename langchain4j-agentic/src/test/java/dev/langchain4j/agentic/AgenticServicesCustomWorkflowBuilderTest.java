package dev.langchain4j.agentic;

import dev.langchain4j.agentic.workflow.*;
import dev.langchain4j.agentic.workflow.impl.WorkflowAgentsBuilderImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class AgenticServicesCustomWorkflowBuilderTest {

    static class TrackingWorkflowAgentsBuilder implements WorkflowAgentsBuilder {
        boolean used;
        <X> X mark(X x){ used = true; return x; }
        @Override public SequentialAgentService<UntypedAgent> sequenceBuilder() { return mark(WorkflowAgentsBuilderImpl.INSTANCE.sequenceBuilder()); }
        @Override public <T> SequentialAgentService<T> sequenceBuilder(Class<T> agentServiceClass) { return mark(WorkflowAgentsBuilderImpl.INSTANCE.sequenceBuilder(agentServiceClass)); }
        @Override public ParallelAgentService<UntypedAgent> parallelBuilder() { return mark(WorkflowAgentsBuilderImpl.INSTANCE.parallelBuilder()); }
        @Override public <T> ParallelAgentService<T> parallelBuilder(Class<T> agentServiceClass) { return mark(WorkflowAgentsBuilderImpl.INSTANCE.parallelBuilder(agentServiceClass)); }
        @Override public LoopAgentService<UntypedAgent> loopBuilder() { return mark(WorkflowAgentsBuilderImpl.INSTANCE.loopBuilder()); }
        @Override public <T> LoopAgentService<T> loopBuilder(Class<T> agentServiceClass) { return mark(WorkflowAgentsBuilderImpl.INSTANCE.loopBuilder(agentServiceClass)); }
        @Override public ConditionalAgentService<UntypedAgent> conditionalBuilder() { return mark(WorkflowAgentsBuilderImpl.INSTANCE.conditionalBuilder()); }
        @Override public <T> ConditionalAgentService<T> conditionalBuilder(Class<T> agentServiceClass) { return mark(WorkflowAgentsBuilderImpl.INSTANCE.conditionalBuilder(agentServiceClass)); }
    }

    @Test
    @DisplayName("setWorkflowAgentsBuilder swaps implementation used by new builders")
    void custom_workflow_builder_is_used() {
        TrackingWorkflowAgentsBuilder tracking = new TrackingWorkflowAgentsBuilder();
        AgenticServices.setWorkflowAgentsBuilder(tracking);
        AgenticServices.sequentialAgentBuilder();
        assertThat(tracking.used).isTrue();
    }
}
