package dev.langchain4j.agentic.workflow;

import dev.langchain4j.agentic.UntypedAgent;
import dev.langchain4j.agentic.workflow.impl.ParallelAgentServiceImpl;
import java.util.concurrent.Executor;

public interface ParallelAgentService<T> extends WorkflowService<ParallelAgentService<T>, T> {

    ParallelAgentService<T> executor(Executor executor);

    final class Builder<T> implements ParallelAgentService<T> {
        private final ParallelAgentServiceImpl<T> delegate;

        private Builder(ParallelAgentServiceImpl<T> delegate) {
            this.delegate = delegate;
        }

        public static Builder<UntypedAgent> create() {
            return new Builder<>(ParallelAgentServiceImpl.builder());
        }

        public static <T> Builder<T> create(Class<T> agentServiceClass) {
            return new Builder<>(ParallelAgentServiceImpl.builder(agentServiceClass));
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

        @Override
        public Builder<T> executor(Executor executor) {
            delegate.executor(executor);
            return this;
        }
    }
}
