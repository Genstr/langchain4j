package dev.langchain4j.agentic.workflow;

import java.util.concurrent.Executor;

/**
 * @deprecated Replaced by {@link ParallelAgentService}. Use {@code AgenticServices.parallelAgentBuilder()} returning
 * a {@link ParallelAgentService} instead of this transitional interface.
 */
@Deprecated(forRemoval = false)
public interface ParallelAgentBuilder<T> extends ParallelAgentService<T> {

    @Override
    ParallelAgentBuilder<T> executor(Executor executor);
}
