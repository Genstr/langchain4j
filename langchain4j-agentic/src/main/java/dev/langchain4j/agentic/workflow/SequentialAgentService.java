package dev.langchain4j.agentic.workflow;

import dev.langchain4j.agentic.UntypedAgent;
import dev.langchain4j.agentic.workflow.impl.SequentialAgentServiceImpl;

public interface SequentialAgentService<T> extends WorkflowService<SequentialAgentService<T>, T> {

    /**
     * Builder for creating sequential workflow agents with a fluent API.
     * It delegates to the existing implementation while exposing a proper Builder type.
     */
    final class Builder<T> implements SequentialAgentService<T> {
        private final SequentialAgentServiceImpl<T> delegate;

        private Builder(SequentialAgentServiceImpl<T> delegate) {
            this.delegate = delegate;
        }

        public static Builder<UntypedAgent> create() {
            return new Builder<>(SequentialAgentServiceImpl.builder());
        }

        public static <T> Builder<T> create(Class<T> agentServiceClass) {
            return new Builder<>(SequentialAgentServiceImpl.builder(agentServiceClass));
        }

        @Override
        public T build() {
            return delegate.build();
        }

        @Override
        public Builder<T> subAgents(Object... agents) {
            delegate.subAgents(agents);
            return this;
        }

        @Override
        public Builder<T> subAgents(java.util.List<dev.langchain4j.agentic.internal.AgentExecutor> agentExecutors) {
            delegate.subAgents(agentExecutors);
            return this;
        }

        @Override
        public Builder<T> beforeCall(
                java.util.function.Consumer<dev.langchain4j.agentic.scope.AgenticScope> beforeCall) {
            delegate.beforeCall(beforeCall);
            return this;
        }

        @Override
        public Builder<T> name(String name) {
            delegate.name(name);
            return this;
        }

        @Override
        public Builder<T> description(String description) {
            delegate.description(description);
            return this;
        }

        @Override
        public Builder<T> outputName(String outputName) {
            delegate.outputName(outputName);
            return this;
        }

        @Override
        public Builder<T> output(
                java.util.function.Function<dev.langchain4j.agentic.scope.AgenticScope, Object> output) {
            delegate.output(output);
            return this;
        }

        @Override
        public Builder<T> errorHandler(
                java.util.function.Function<
                                dev.langchain4j.agentic.agent.ErrorContext,
                                dev.langchain4j.agentic.agent.ErrorRecoveryResult>
                        errorHandler) {
            delegate.errorHandler(errorHandler);
            return this;
        }
    }
}
