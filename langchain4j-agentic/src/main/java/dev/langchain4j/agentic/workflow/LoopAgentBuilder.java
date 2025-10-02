package dev.langchain4j.agentic.workflow;

/**
 * Builder interface for constructing a loop workflow agent.
 * <p>
 * Transitional: extends deprecated {@link LoopAgentService} so existing usages that relied on
 * the service type continue to compile while adopting the clearer *Builder naming.
 *
 * @param <T> the agent service interface type
 */
public interface LoopAgentBuilder<T> extends LoopAgentService<T> {
    // Marker interface combining fluent configuration methods + build()
}
// marker
