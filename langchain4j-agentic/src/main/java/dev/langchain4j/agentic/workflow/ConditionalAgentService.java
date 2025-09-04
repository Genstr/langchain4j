package dev.langchain4j.agentic.workflow;

import dev.langchain4j.agentic.UntypedAgent;
import dev.langchain4j.agentic.agent.ErrorContext;
import dev.langchain4j.agentic.agent.ErrorRecoveryResult;
import dev.langchain4j.agentic.scope.AgenticScope;
import dev.langchain4j.agentic.internal.AgentExecutor;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public interface ConditionalAgentService<T> extends WorkflowService<ConditionalAgentService<T>, T> {

    ConditionalAgentService<T> subAgents(Predicate<AgenticScope> condition, Object... agents);

    ConditionalAgentService<T> subAgents(Predicate<AgenticScope> condition, List<AgentExecutor> agentExecutors);

    ConditionalAgentService<T> subAgent(Predicate<AgenticScope> condition, AgentExecutor agentExecutor);
    
    /**
     * Builder class for ConditionalAgentService following the Java Builder pattern.
     * This provides a fluent API for configuring and building conditional agent services.
     */
    public static class ConditionalAgentServiceBuilder<T> {
        
        private final Class<T> agentServiceClass;
        private final ConditionalAgentService<T> delegate;
        
        private ConditionalAgentServiceBuilder(Class<T> agentServiceClass) {
            this.agentServiceClass = agentServiceClass;
            this.delegate = createDelegate(agentServiceClass);
        }
        
        private ConditionalAgentServiceBuilder() {
            this.agentServiceClass = (Class<T>) UntypedAgent.class;
            this.delegate = createDelegate(agentServiceClass);
        }
        
        @SuppressWarnings("unchecked")
        private ConditionalAgentService<T> createDelegate(Class<T> agentServiceClass) {
            if (agentServiceClass == UntypedAgent.class) {
                return (ConditionalAgentService<T>) dev.langchain4j.agentic.AgenticServices.conditionalBuilder();
            } else {
                return dev.langchain4j.agentic.AgenticServices.conditionalBuilder(agentServiceClass);
            }
        }
        
        public ConditionalAgentServiceBuilder<T> subAgents(Object... agents) {
            delegate.subAgents(agents);
            return this;
        }
        
        public ConditionalAgentServiceBuilder<T> subAgents(List<AgentExecutor> agentExecutors) {
            delegate.subAgents(agentExecutors);
            return this;
        }
        
        public ConditionalAgentServiceBuilder<T> beforeCall(Consumer<AgenticScope> beforeCall) {
            delegate.beforeCall(beforeCall);
            return this;
        }
        
        public ConditionalAgentServiceBuilder<T> name(String name) {
            delegate.name(name);
            return this;
        }
        
        public ConditionalAgentServiceBuilder<T> description(String description) {
            delegate.description(description);
            return this;
        }
        
        public ConditionalAgentServiceBuilder<T> outputName(String outputName) {
            delegate.outputName(outputName);
            return this;
        }
        
        public ConditionalAgentServiceBuilder<T> output(Function<AgenticScope, Object> output) {
            delegate.output(output);
            return this;
        }
        
        public ConditionalAgentServiceBuilder<T> errorHandler(Function<ErrorContext, ErrorRecoveryResult> errorHandler) {
            delegate.errorHandler(errorHandler);
            return this;
        }
        
        public ConditionalAgentServiceBuilder<T> subAgents(Predicate<AgenticScope> condition, Object... agents) {
            delegate.subAgents(condition, agents);
            return this;
        }
        
        public ConditionalAgentServiceBuilder<T> subAgents(Predicate<AgenticScope> condition, List<AgentExecutor> agentExecutors) {
            delegate.subAgents(condition, agentExecutors);
            return this;
        }
        
        public ConditionalAgentServiceBuilder<T> subAgent(Predicate<AgenticScope> condition, AgentExecutor agentExecutor) {
            delegate.subAgent(condition, agentExecutor);
            return this;
        }
        
        public T build() {
            return delegate.build();
        }
        
        public static ConditionalAgentServiceBuilder<UntypedAgent> builder() {
            return new ConditionalAgentServiceBuilder<>();
        }
        
        public static <T> ConditionalAgentServiceBuilder<T> builder(Class<T> agentServiceClass) {
            return new ConditionalAgentServiceBuilder<>(agentServiceClass);
        }
    }
}
