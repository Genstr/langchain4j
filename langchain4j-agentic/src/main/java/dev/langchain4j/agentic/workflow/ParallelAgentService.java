package dev.langchain4j.agentic.workflow;

import dev.langchain4j.agentic.UntypedAgent;
import dev.langchain4j.agentic.agent.ErrorContext;
import dev.langchain4j.agentic.agent.ErrorRecoveryResult;
import dev.langchain4j.agentic.scope.AgenticScope;
import dev.langchain4j.agentic.internal.AgentExecutor;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Function;

public interface ParallelAgentService<T> extends WorkflowService<ParallelAgentService<T>, T> {

    ParallelAgentService<T> executor(Executor executor);
    
    /**
     * Builder class for ParallelAgentService following the Java Builder pattern.
     * This provides a fluent API for configuring and building parallel agent services.
     */
    public static class ParallelAgentServiceBuilder<T> {
        
        private final Class<T> agentServiceClass;
        private final ParallelAgentService<T> delegate;
        
        private ParallelAgentServiceBuilder(Class<T> agentServiceClass) {
            this.agentServiceClass = agentServiceClass;
            this.delegate = createDelegate(agentServiceClass);
        }
        
        private ParallelAgentServiceBuilder() {
            this.agentServiceClass = (Class<T>) UntypedAgent.class;
            this.delegate = createDelegate(agentServiceClass);
        }
        
        @SuppressWarnings("unchecked")
        private ParallelAgentService<T> createDelegate(Class<T> agentServiceClass) {
            if (agentServiceClass == UntypedAgent.class) {
                return (ParallelAgentService<T>) dev.langchain4j.agentic.AgenticServices.parallelBuilder();
            } else {
                return dev.langchain4j.agentic.AgenticServices.parallelBuilder(agentServiceClass);
            }
        }
        
        public ParallelAgentServiceBuilder<T> subAgents(Object... agents) {
            delegate.subAgents(agents);
            return this;
        }
        
        public ParallelAgentServiceBuilder<T> subAgents(List<AgentExecutor> agentExecutors) {
            delegate.subAgents(agentExecutors);
            return this;
        }
        
        public ParallelAgentServiceBuilder<T> beforeCall(Consumer<AgenticScope> beforeCall) {
            delegate.beforeCall(beforeCall);
            return this;
        }
        
        public ParallelAgentServiceBuilder<T> name(String name) {
            delegate.name(name);
            return this;
        }
        
        public ParallelAgentServiceBuilder<T> description(String description) {
            delegate.description(description);
            return this;
        }
        
        public ParallelAgentServiceBuilder<T> outputName(String outputName) {
            delegate.outputName(outputName);
            return this;
        }
        
        public ParallelAgentServiceBuilder<T> output(Function<AgenticScope, Object> output) {
            delegate.output(output);
            return this;
        }
        
        public ParallelAgentServiceBuilder<T> errorHandler(Function<ErrorContext, ErrorRecoveryResult> errorHandler) {
            delegate.errorHandler(errorHandler);
            return this;
        }
        
        public ParallelAgentServiceBuilder<T> executor(Executor executor) {
            delegate.executor(executor);
            return this;
        }
        
        public T build() {
            return delegate.build();
        }
        
        public static ParallelAgentServiceBuilder<UntypedAgent> builder() {
            return new ParallelAgentServiceBuilder<>();
        }
        
        public static <T> ParallelAgentServiceBuilder<T> builder(Class<T> agentServiceClass) {
            return new ParallelAgentServiceBuilder<>(agentServiceClass);
        }
    }
}
