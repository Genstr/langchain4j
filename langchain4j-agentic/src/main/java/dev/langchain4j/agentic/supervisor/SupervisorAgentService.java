package dev.langchain4j.agentic.supervisor;

import dev.langchain4j.agentic.UntypedAgent;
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

    SupervisorAgentService<T> name(String outputName);

    SupervisorAgentService<T> description(String outputName);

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
    
    /**
     * Builder class for SupervisorAgentService following the Java Builder pattern.
     * This provides a fluent API for configuring and building supervisor agent services.
     */
    public static class SupervisorAgentServiceBuilder<T> {
        
        private final Class<T> agentServiceClass;
        private final SupervisorAgentService<T> delegate;
        
        private SupervisorAgentServiceBuilder(Class<T> agentServiceClass) {
            this.agentServiceClass = agentServiceClass;
            this.delegate = createDelegate(agentServiceClass);
        }
        
        private SupervisorAgentServiceBuilder() {
            this.agentServiceClass = (Class<T>) UntypedAgent.class;
            this.delegate = createDelegate(agentServiceClass);
        }
        
        @SuppressWarnings("unchecked")
        private SupervisorAgentService<T> createDelegate(Class<T> agentServiceClass) {
            if (agentServiceClass == UntypedAgent.class) {
                return (SupervisorAgentService<T>) dev.langchain4j.agentic.AgenticServices.supervisorBuilder();
            } else {
                return dev.langchain4j.agentic.AgenticServices.supervisorBuilder(agentServiceClass);
            }
        }
        
        public SupervisorAgentServiceBuilder<T> chatModel(ChatModel chatModel) {
            delegate.chatModel(chatModel);
            return this;
        }
        
        public SupervisorAgentServiceBuilder<T> name(String name) {
            delegate.name(name);
            return this;
        }
        
        public SupervisorAgentServiceBuilder<T> description(String description) {
            delegate.description(description);
            return this;
        }
        
        public SupervisorAgentServiceBuilder<T> outputName(String outputName) {
            delegate.outputName(outputName);
            return this;
        }
        
        public SupervisorAgentServiceBuilder<T> requestGenerator(Function<AgenticScope, String> requestGenerator) {
            delegate.requestGenerator(requestGenerator);
            return this;
        }
        
        public SupervisorAgentServiceBuilder<T> contextGenerationStrategy(SupervisorContextStrategy contextStrategy) {
            delegate.contextGenerationStrategy(contextStrategy);
            return this;
        }
        
        public SupervisorAgentServiceBuilder<T> responseStrategy(SupervisorResponseStrategy responseStrategy) {
            delegate.responseStrategy(responseStrategy);
            return this;
        }
        
        public SupervisorAgentServiceBuilder<T> supervisorContext(String supervisorContext) {
            delegate.supervisorContext(supervisorContext);
            return this;
        }
        
        public SupervisorAgentServiceBuilder<T> subAgents(Object... agents) {
            delegate.subAgents(agents);
            return this;
        }
        
        public SupervisorAgentServiceBuilder<T> subAgents(List<AgentExecutor> agentExecutors) {
            delegate.subAgents(agentExecutors);
            return this;
        }
        
        public SupervisorAgentServiceBuilder<T> maxAgentsInvocations(int maxAgentsInvocations) {
            delegate.maxAgentsInvocations(maxAgentsInvocations);
            return this;
        }
        
        public SupervisorAgentServiceBuilder<T> output(Function<AgenticScope, Object> output) {
            delegate.output(output);
            return this;
        }
        
        public SupervisorAgentServiceBuilder<T> errorHandler(Function<ErrorContext, ErrorRecoveryResult> errorHandler) {
            delegate.errorHandler(errorHandler);
            return this;
        }
        
        public T build() {
            return delegate.build();
        }
        
        public static SupervisorAgentServiceBuilder<UntypedAgent> builder() {
            return new SupervisorAgentServiceBuilder<>();
        }
        
        public static <T> SupervisorAgentServiceBuilder<T> builder(Class<T> agentServiceClass) {
            return new SupervisorAgentServiceBuilder<>(agentServiceClass);
        }
    }
}
