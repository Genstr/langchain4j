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

public interface LoopAgentService<T> extends WorkflowService<LoopAgentService<T>, T> {

    LoopAgentService<T> maxIterations(int maxIterations);

    LoopAgentService<T> exitCondition(Predicate<AgenticScope> exitCondition);
    
    /**
     * Builder class for LoopAgentService following the Java Builder pattern.
     * This provides a fluent API for configuring and building loop agent services.
     */
    public static class LoopAgentServiceBuilder<T> {
        
        private final Class<T> agentServiceClass;
        private final LoopAgentService<T> delegate;
        
        private LoopAgentServiceBuilder(Class<T> agentServiceClass) {
            this.agentServiceClass = agentServiceClass;
            this.delegate = createDelegate(agentServiceClass);
        }
        
        private LoopAgentServiceBuilder() {
            this.agentServiceClass = (Class<T>) UntypedAgent.class;
            this.delegate = createDelegate(agentServiceClass);
        }
        
        @SuppressWarnings("unchecked")
        private LoopAgentService<T> createDelegate(Class<T> agentServiceClass) {
            if (agentServiceClass == UntypedAgent.class) {
                return (LoopAgentService<T>) dev.langchain4j.agentic.AgenticServices.loopBuilder();
            } else {
                return dev.langchain4j.agentic.AgenticServices.loopBuilder(agentServiceClass);
            }
        }
        
        public LoopAgentServiceBuilder<T> subAgents(Object... agents) {
            delegate.subAgents(agents);
            return this;
        }
        
        public LoopAgentServiceBuilder<T> subAgents(List<AgentExecutor> agentExecutors) {
            delegate.subAgents(agentExecutors);
            return this;
        }
        
        public LoopAgentServiceBuilder<T> beforeCall(Consumer<AgenticScope> beforeCall) {
            delegate.beforeCall(beforeCall);
            return this;
        }
        
        public LoopAgentServiceBuilder<T> name(String name) {
            delegate.name(name);
            return this;
        }
        
        public LoopAgentServiceBuilder<T> description(String description) {
            delegate.description(description);
            return this;
        }
        
        public LoopAgentServiceBuilder<T> outputName(String outputName) {
            delegate.outputName(outputName);
            return this;
        }
        
        public LoopAgentServiceBuilder<T> output(Function<AgenticScope, Object> output) {
            delegate.output(output);
            return this;
        }
        
        public LoopAgentServiceBuilder<T> errorHandler(Function<ErrorContext, ErrorRecoveryResult> errorHandler) {
            delegate.errorHandler(errorHandler);
            return this;
        }
        
        public LoopAgentServiceBuilder<T> maxIterations(int maxIterations) {
            delegate.maxIterations(maxIterations);
            return this;
        }
        
        public LoopAgentServiceBuilder<T> exitCondition(Predicate<AgenticScope> exitCondition) {
            delegate.exitCondition(exitCondition);
            return this;
        }
        
        public T build() {
            return delegate.build();
        }
        
        public static LoopAgentServiceBuilder<UntypedAgent> builder() {
            return new LoopAgentServiceBuilder<>();
        }
        
        public static <T> LoopAgentServiceBuilder<T> builder(Class<T> agentServiceClass) {
            return new LoopAgentServiceBuilder<>(agentServiceClass);
        }
    }
}
