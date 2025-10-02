package dev.langchain4j.agentic.workflow;

/**
 * @deprecated Use {@link SequentialAgentBuilder} obtained via AgenticServices.sequenceBuilder() instead.
 */
@Deprecated(forRemoval = false)
public interface SequentialAgentService<T> extends WorkflowService<SequentialAgentService<T>, T> {

}
