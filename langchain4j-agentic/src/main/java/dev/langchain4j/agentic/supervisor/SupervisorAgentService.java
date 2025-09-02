package dev.langchain4j.agentic.supervisor;

import dev.langchain4j.agentic.agent.ErrorContext;
import dev.langchain4j.agentic.agent.ErrorRecoveryResult;
import dev.langchain4j.agentic.internal.AgentExecutor;
import dev.langchain4j.agentic.scope.AgenticScope;
import dev.langchain4j.model.chat.ChatModel;
import java.util.List;
import java.util.function.Function;

public interface SupervisorAgentService<T> {

    T build();

    SupervisorAgentService<T> chatModel(ChatModel chatModel);

    SupervisorAgentService<T> name(String name);

    SupervisorAgentService<T> description(String description);

    SupervisorAgentService<T> outputName(String outputName);

    SupervisorAgentService<T> requestGenerator(Function<AgenticScope, String> requestGenerator);

    SupervisorAgentService<T> contextGenerationStrategy(SupervisorContextStrategy contextStrategy);

    SupervisorAgentService<T> responseStrategy(SupervisorResponseStrategy responseStrategy);

    SupervisorAgentService<T> supervisorContext(String supervisorContext);

    SupervisorAgentService<T> subAgents(Object... agents);

    SupervisorAgentService<T> subAgents(List<AgentExecutor> agentExecutors);

    SupervisorAgentService<T> maxAgentsInvocations(int maxAgentsInvocations);

    SupervisorAgentService<T> output(Function<AgenticScope, Object> output);

    SupervisorAgentService<T> errorHandler(Function<ErrorContext, ErrorRecoveryResult> errorHandler);

    final class Builder<T> implements SupervisorAgentService<T> {
        private final SupervisorAgentServiceImpl<T> delegate;

        private Builder(SupervisorAgentServiceImpl<T> delegate) {
            this.delegate = delegate;
        }

        public static Builder<SupervisorAgent> create() {
            return new Builder<>(SupervisorAgentServiceImpl.builderImpl());
        }

        public static <T> Builder<T> create(Class<T> agentServiceClass) {
            return new Builder<>(SupervisorAgentServiceImpl.builderImpl(agentServiceClass));
        }

        @Override
        public T build() {
            return delegate.build();
        }

        @Override
        public Builder<T> chatModel(ChatModel chatModel) {
            delegate.chatModel(chatModel);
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
        public Builder<T> requestGenerator(Function<AgenticScope, String> requestGenerator) {
            delegate.requestGenerator(requestGenerator);
            return this;
        }

        @Override
        public Builder<T> contextGenerationStrategy(SupervisorContextStrategy contextStrategy) {
            delegate.contextGenerationStrategy(contextStrategy);
            return this;
        }

        @Override
        public Builder<T> responseStrategy(SupervisorResponseStrategy responseStrategy) {
            delegate.responseStrategy(responseStrategy);
            return this;
        }

        @Override
        public Builder<T> supervisorContext(String supervisorContext) {
            delegate.supervisorContext(supervisorContext);
            return this;
        }

        @Override
        public Builder<T> subAgents(Object... agents) {
            delegate.subAgents(agents);
            return this;
        }

        @Override
        public Builder<T> subAgents(List<AgentExecutor> agentExecutors) {
            delegate.subAgents(agentExecutors);
            return this;
        }

        @Override
        public Builder<T> maxAgentsInvocations(int maxAgentsInvocations) {
            delegate.maxAgentsInvocations(maxAgentsInvocations);
            return this;
        }

        @Override
        public Builder<T> output(Function<AgenticScope, Object> output) {
            delegate.output(output);
            return this;
        }

        @Override
        public Builder<T> errorHandler(Function<ErrorContext, ErrorRecoveryResult> errorHandler) {
            delegate.errorHandler(errorHandler);
            return this;
        }
    }
}
