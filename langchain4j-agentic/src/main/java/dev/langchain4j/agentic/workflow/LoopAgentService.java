package dev.langchain4j.agentic.workflow;

import dev.langchain4j.agentic.UntypedAgent;
import dev.langchain4j.agentic.scope.AgenticScope;
import dev.langchain4j.agentic.workflow.impl.LoopAgentServiceImpl;
import java.util.function.Predicate;

public interface LoopAgentService<T> extends WorkflowService<LoopAgentService<T>, T> {

    LoopAgentService<T> maxIterations(int maxIterations);

    LoopAgentService<T> exitCondition(Predicate<AgenticScope> exitCondition);

    final class Builder<T> implements LoopAgentService<T> {
        private final LoopAgentServiceImpl<T> delegate;

        private Builder(LoopAgentServiceImpl<T> delegate) {
            this.delegate = delegate;
        }

        public static Builder<UntypedAgent> create() {
            return new Builder<>(LoopAgentServiceImpl.builder());
        }

        public static <T> Builder<T> create(Class<T> agentServiceClass) {
            return new Builder<>(LoopAgentServiceImpl.builder(agentServiceClass));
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
        public Builder<T> maxIterations(int maxIterations) {
            delegate.maxIterations(maxIterations);
            return this;
        }

        @Override
        public Builder<T> exitCondition(Predicate<AgenticScope> exitCondition) {
            delegate.exitCondition(exitCondition);
            return this;
        }
    }
}
