package dev.langchain4j.agentic.workflow;

import java.util.concurrent.Executor;

/**
 * @deprecated Use {@link ParallelAgentBuilder} obtained via AgenticServices.parallelBuilder() instead.
 */
@Deprecated(forRemoval = false)
public interface ParallelAgentService<T> extends WorkflowService<ParallelAgentService<T>, T> {

    ParallelAgentService<T> executor(Executor executor);
}
