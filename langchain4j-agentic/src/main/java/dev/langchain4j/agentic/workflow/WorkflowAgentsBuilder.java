package dev.langchain4j.agentic.workflow;

import dev.langchain4j.agentic.UntypedAgent;

public interface WorkflowAgentsBuilder {
    SequentialAgentService.Builder<UntypedAgent> sequenceBuilder();

    <T> SequentialAgentService.Builder<T> sequenceBuilder(Class<T> agentServiceClass);

    ParallelAgentService.Builder<UntypedAgent> parallelBuilder();

    <T> ParallelAgentService.Builder<T> parallelBuilder(Class<T> agentServiceClass);

    LoopAgentService.Builder<UntypedAgent> loopBuilder();

    <T> LoopAgentService.Builder<T> loopBuilder(Class<T> agentServiceClass);

    ConditionalAgentService.Builder<UntypedAgent> conditionalBuilder();

    <T> ConditionalAgentService.Builder<T> conditionalBuilder(Class<T> agentServiceClass);
}
