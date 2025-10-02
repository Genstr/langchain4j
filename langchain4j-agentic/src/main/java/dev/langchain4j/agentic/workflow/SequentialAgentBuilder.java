package dev.langchain4j.agentic.workflow;

/**
 * @deprecated Replaced by the existing {@link SequentialAgentService} API.
 * Use {@code AgenticServices.sequentialAgentBuilder()} which returns a {@link SequentialAgentService}.
 */
@Deprecated(forRemoval = false)
public interface SequentialAgentBuilder<T> extends SequentialAgentService<T> {
}
