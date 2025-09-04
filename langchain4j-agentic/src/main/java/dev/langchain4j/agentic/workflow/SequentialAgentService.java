package dev.langchain4j.agentic.workflow;

import dev.langchain4j.agentic.UntypedAgent;
import dev.langchain4j.agentic.agent.ErrorContext;
import dev.langchain4j.agentic.agent.ErrorRecoveryResult;
import dev.langchain4j.agentic.scope.AgenticScope;
import dev.langchain4j.agentic.internal.AgentExecutor;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public interface SequentialAgentService<T> extends WorkflowService<SequentialAgentService<T>, T> {

    /**
     * Builder class for SequentialAgentService following the Java Builder pattern.
     * This provides a fluent API for configuring and building sequential agent services.
     */
    public static class SequentialAgentServiceBuilder<T> {
        
        private final Class<T> agentServiceClass;
        private final SequentialAgentService<T> delegate;
        
        private SequentialAgentServiceBuilder(Class<T> agentServiceClass) {
            this.agentServiceClass = agentServiceClass;
            this.delegate = createDelegate(agentServiceClass);
        }
        
        private SequentialAgentServiceBuilder() {
            this.agentServiceClass = (Class<T>) UntypedAgent.class;
            this.delegate = createDelegate(agentServiceClass);
        }
        
        @SuppressWarnings("unchecked")
        private SequentialAgentService<T> createDelegate(Class<T> agentServiceClass) {
            if (agentServiceClass == UntypedAgent.class) {
                return (SequentialAgentService<T>) dev.langchain4j.agentic.AgenticServices.sequenceBuilder();
            } else {
                return dev.langchain4j.agentic.AgenticServices.sequenceBuilder(agentServiceClass);
            }
        }
        
        public SequentialAgentServiceBuilder<T> subAgents(Object... agents) {
            delegate.subAgents(agents);
            return this;
        }
        
        public SequentialAgentServiceBuilder<T> subAgents(List<AgentExecutor> agentExecutors) {
            delegate.subAgents(agentExecutors);
            return this;
        }
        
        public SequentialAgentServiceBuilder<T> beforeCall(Consumer<AgenticScope> beforeCall) {
            delegate.beforeCall(beforeCall);
            return this;
        }
        
        public SequentialAgentServiceBuilder<T> name(String name) {
            delegate.name(name);
            return this;
        }
        
        public SequentialAgentServiceBuilder<T> description(String description) {
            delegate.description(description);
            return this;
        }
        
        public SequentialAgentServiceBuilder<T> outputName(String outputName) {
            delegate.outputName(outputName);
            return this;
        }
        
        public SequentialAgentServiceBuilder<T> output(Function<AgenticScope, Object> output) {
            delegate.output(output);
            return this;
        }
        
        public SequentialAgentServiceBuilder<T> errorHandler(Function<ErrorContext, ErrorRecoveryResult> errorHandler) {
            delegate.errorHandler(errorHandler);
            return this;
        }
        
        public T build() {
            return delegate.build();
        }
        
        public static SequentialAgentServiceBuilder<UntypedAgent> builder() {
            return new SequentialAgentServiceBuilder<>();
        }
        
        public static <T> SequentialAgentServiceBuilder<T> builder(Class<T> agentServiceClass) {
            return new SequentialAgentServiceBuilder<>(agentServiceClass);
        }
    }
}
