package dev.langchain4j.agentic.workflow.impl;

import dev.langchain4j.agentic.UntypedAgent;
import dev.langchain4j.agentic.workflow.ConditionalAgentService;
import dev.langchain4j.agentic.workflow.LoopAgentService;
import dev.langchain4j.agentic.workflow.ParallelAgentService;
import dev.langchain4j.agentic.workflow.SequentialAgentService;
import dev.langchain4j.agentic.workflow.WorkflowAgentsBuilder;

public enum WorkflowAgentsBuilderImpl implements WorkflowAgentsBuilder {
    INSTANCE;

    @Override
    public SequentialAgentService.Builder<UntypedAgent> sequenceBuilder() {
        return SequentialAgentService.Builder.create();
    }

    @Override
    public <T> SequentialAgentService.Builder<T> sequenceBuilder(final Class<T> agentServiceClass) {
        return SequentialAgentService.Builder.create(agentServiceClass);
    }

    @Override
    public ParallelAgentService.Builder<UntypedAgent> parallelBuilder() {
        return ParallelAgentService.Builder.create();
    }

    @Override
    public <T> ParallelAgentService.Builder<T> parallelBuilder(final Class<T> agentServiceClass) {
        return ParallelAgentService.Builder.create(agentServiceClass);
    }

    @Override
    public LoopAgentService.Builder<UntypedAgent> loopBuilder() {
        return LoopAgentService.Builder.create();
    }

    @Override
    public <T> LoopAgentService.Builder<T> loopBuilder(final Class<T> agentServiceClass) {
        return LoopAgentService.Builder.create(agentServiceClass);
    }

    @Override
    public ConditionalAgentService.Builder<UntypedAgent> conditionalBuilder() {
        return ConditionalAgentService.Builder.create();
    }

    @Override
    public <T> ConditionalAgentService.Builder<T> conditionalBuilder(final Class<T> agentServiceClass) {
        return ConditionalAgentService.Builder.create(agentServiceClass);
    }
}
