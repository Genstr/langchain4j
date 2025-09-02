package dev.langchain4j.agentic.workflow;

import dev.langchain4j.agentic.UntypedAgent;
import dev.langchain4j.agentic.internal.AgentExecutor;
import dev.langchain4j.agentic.scope.AgenticScope;
import dev.langchain4j.agentic.workflow.impl.ConditionalAgentServiceImpl;
import java.util.List;
import java.util.function.Predicate;

public interface ConditionalAgentService<T> extends WorkflowService<ConditionalAgentService<T>, T> {

    ConditionalAgentService<T> subAgents(Predicate<AgenticScope> condition, Object... agents);

    ConditionalAgentService<T> subAgents(Predicate<AgenticScope> condition, List<AgentExecutor> agentExecutors);

    ConditionalAgentService<T> subAgent(Predicate<AgenticScope> condition, AgentExecutor agentExecutor);

    final class Builder<T> implements ConditionalAgentService<T> {
        private final ConditionalAgentServiceImpl<T> delegate;

        private Builder(ConditionalAgentServiceImpl<T> delegate) {
            this.delegate = delegate;
        }

        public static Builder<UntypedAgent> create() {
            return new Builder<>(ConditionalAgentServiceImpl.builder());
        }

        public static <T> Builder<T> create(Class<T> agentServiceClass) {
            return new Builder<>(ConditionalAgentServiceImpl.builder(agentServiceClass));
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

        public Builder<T> subAgents(
                java.util.function.Predicate<dev.langchain4j.agentic.scope.AgenticScope> condition, Object... agents) {
            delegate.subAgents(condition, agents);
            return this;
        }

        public Builder<T> subAgents(
                java.util.function.Predicate<dev.langchain4j.agentic.scope.AgenticScope> condition,
                java.util.List<dev.langchain4j.agentic.internal.AgentExecutor> agentExecutors) {
            delegate.subAgents(condition, agentExecutors);
            return this;
        }

        @Override
        public Builder<T> subAgent(Predicate<AgenticScope> condition, AgentExecutor agentExecutor) {
            delegate.subAgent(condition, agentExecutor);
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
