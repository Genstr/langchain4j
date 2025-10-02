package dev.langchain4j.agentic;

import dev.langchain4j.agentic.agent.AgentBuilder;
import dev.langchain4j.agentic.agent.ErrorContext;
import dev.langchain4j.agentic.agent.ErrorRecoveryResult;
import dev.langchain4j.agentic.declarative.*;
import dev.langchain4j.agentic.internal.*;
import dev.langchain4j.agentic.supervisor.SupervisorAgent;
import dev.langchain4j.agentic.supervisor.SupervisorAgentBuilder;
import dev.langchain4j.agentic.supervisor.SupervisorAgentServiceImpl;
import dev.langchain4j.agentic.workflow.*; // use service types
import dev.langchain4j.agentic.workflow.impl.WorkflowAgentsBuilderImpl;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.rag.RetrievalAugmentor;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.service.tool.ToolProvider;
import java.lang.reflect.*;
import java.util.*;
import java.util.concurrent.Executor;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

import static dev.langchain4j.agentic.internal.AgentUtil.*;
import static dev.langchain4j.internal.Utils.isNullOrBlank;

/**
 * Provides static factory methods to create and configure various types of agent services.
 */
public class AgenticServices {

    private AgenticServices() {
    }

    private enum WorkflowBuilderProvider {

        INSTANCE;

        private WorkflowAgentsBuilder workflowAgentsBuilder;

        WorkflowBuilderProvider() {
            internalSetWorkflowAgentsBuilder(loadWorkflowAgentsBuilder());
        }

        private static WorkflowAgentsBuilder loadWorkflowAgentsBuilder() {
            ServiceLoader<WorkflowAgentsBuilder> loader =
                    ServiceLoader.load(WorkflowAgentsBuilder.class);

            for (WorkflowAgentsBuilder builder : loader) {
                return builder; // Return the first builder found
            }
            return WorkflowAgentsBuilderImpl.INSTANCE; // Use default implementation
        }

        private void internalSetWorkflowAgentsBuilder(final WorkflowAgentsBuilder workflowAgentsBuilder) {
            this.workflowAgentsBuilder = workflowAgentsBuilder;
        }
    }

    /**
     * Explicitly set a WorkflowAgentsBuilder.
     */
    public static void setWorkflowAgentsBuilder(WorkflowAgentsBuilder workflowAgentsBuilder) {
        WorkflowBuilderProvider.INSTANCE.internalSetWorkflowAgentsBuilder(workflowAgentsBuilder);
    }

    private static WorkflowAgentsBuilder workflowAgentsBuilder() {
        return WorkflowBuilderProvider.INSTANCE.workflowAgentsBuilder;
    }

    /**
     * Creates an agent builder for the given agent service class.
     *
     * @param agentServiceClass the class of the agent service
     * @return a new AgentBuilder instance
     */
    public static <T> AgentBuilder<T> agentBuilder(Class<T> agentServiceClass) {
        return new AgentBuilder<>(agentServiceClass, validateAgentClass(agentServiceClass));
    }

    /**
     * Creates a builder for an agent implementing the human-in-the-loop pattern.
     */
    public static HumanInTheLoop.HumanInTheLoopBuilder humanInTheLoopBuilder() {
        return new HumanInTheLoop.HumanInTheLoopBuilder();
    }

    // ----------------------------------------------------------------------
    // New descriptive workflow builder factory methods (preferred API)
    // ----------------------------------------------------------------------

    /**
     * Preferred descriptive alternative to {@link #sequenceBuilder()}.
     *
     * @return a builder for an untyped sequential workflow agent.
     */
    public static SequentialAgentService<UntypedAgent> sequentialAgentBuilder() {
        return workflowAgentsBuilder().sequenceBuilder();
    }

    /**
     * Preferred descriptive alternative to {@link #sequenceBuilder(Class)}.
     *
     * @param agentServiceClass typed agent service interface
     * @return a sequential workflow agent builder
     */
    public static <T> SequentialAgentService<T> sequentialAgentBuilder(Class<T> agentServiceClass) {
        return workflowAgentsBuilder().sequenceBuilder(agentServiceClass);
    }

    /**
     * Preferred descriptive alternative to {@link #parallelBuilder()}.
     *
     * @return a builder for an untyped parallel workflow agent.
     */
    public static ParallelAgentService<UntypedAgent> parallelAgentBuilder() {
        return workflowAgentsBuilder().parallelBuilder();
    }

    /**
     * Preferred descriptive alternative to {@link #parallelBuilder(Class)}.
     *
     * @param agentServiceClass typed agent service interface
     * @return a parallel workflow agent builder
     */
    public static <T> ParallelAgentService<T> parallelAgentBuilder(Class<T> agentServiceClass) {
        return workflowAgentsBuilder().parallelBuilder(agentServiceClass);
    }

    /**
     * Preferred descriptive alternative to {@link #loopBuilder()}.
     *
     * @return a builder for an untyped loop workflow agent.
     */
    public static LoopAgentService<UntypedAgent> loopAgentBuilder() {
        return workflowAgentsBuilder().loopBuilder();
    }

    /**
     * Preferred descriptive alternative to {@link #loopBuilder(Class)}.
     *
     * @param agentServiceClass typed agent service interface
     * @return a loop workflow agent builder
     */
    public static <T> LoopAgentService<T> loopAgentBuilder(Class<T> agentServiceClass) {
        return workflowAgentsBuilder().loopBuilder(agentServiceClass);
    }

    /**
     * Preferred descriptive alternative to {@link #conditionalBuilder()}.
     *
     * @return a builder for an untyped conditional workflow agent.
     */
    public static ConditionalAgentService<UntypedAgent> conditionalAgentBuilder() {
        return workflowAgentsBuilder().conditionalBuilder();
    }

    /**
     * Preferred descriptive alternative to {@link #conditionalBuilder(Class)}.
     *
     * @param agentServiceClass typed agent service interface
     * @return a conditional workflow agent builder
     */
    public static <T> ConditionalAgentService<T> conditionalAgentBuilder(Class<T> agentServiceClass) {
        return workflowAgentsBuilder().conditionalBuilder(agentServiceClass);
    }

    /**
     * Preferred descriptive alternative to {@link #supervisorBuilder()}.
     *
     * @return supervisor agent builder
     */
    public static SupervisorAgentBuilder<SupervisorAgent> supervisorAgentBuilder() {
        return SupervisorAgentServiceImpl.builder();
    }

    /**
     * Preferred descriptive alternative to {@link #supervisorBuilder(Class)}.
     *
     * @param agentServiceClass typed agent service interface
     * @return supervisor agent builder
     */
    public static <T> SupervisorAgentBuilder<T> supervisorAgentBuilder(Class<T> agentServiceClass) {
        return SupervisorAgentServiceImpl.builder(agentServiceClass);
    }

    /**
     * Preferred descriptive alternative to {@link #a2aBuilder(String)}.
     *
     * @param a2aServerUrl server URL
     * @return A2A client builder
     */
    public static A2AClientBuilder<UntypedAgent> a2aClientBuilder(String a2aServerUrl) {
        return A2AService.get().a2aBuilder(a2aServerUrl, UntypedAgent.class);
    }

    /**
     * Preferred descriptive alternative to {@link #a2aBuilder(String, Class)}.
     *
     * @param a2aServerUrl      server URL
     * @param agentServiceClass typed service interface
     * @return A2A client builder
     */
    public static <T> A2AClientBuilder<T> a2aClientBuilder(String a2aServerUrl, Class<T> agentServiceClass) {
        return A2AService.get().a2aBuilder(a2aServerUrl, agentServiceClass);
    }

    // ----------------------------------------------------------------------
    // Existing short-form factory methods marked deprecated
    // ----------------------------------------------------------------------

    /**
     * @deprecated Use {@link #sequentialAgentBuilder()} instead for clarity.
     */
    @Deprecated(forRemoval = false, since = "1.4.0-beta10")
    public static SequentialAgentService<UntypedAgent> sequenceBuilder() {
        return sequentialAgentBuilder();
    }

    /**
     * @deprecated Use {@link #sequentialAgentBuilder(Class)} instead for clarity.
     */
    @Deprecated(forRemoval = false, since = "1.4.0-beta10")
    public static <T> SequentialAgentService<T> sequenceBuilder(Class<T> agentServiceClass) {
        return sequentialAgentBuilder(agentServiceClass);
    }

    /**
     * @deprecated Use {@link #parallelAgentBuilder()} instead for clarity.
     */
    @Deprecated(forRemoval = false, since = "1.4.0-beta10")
    public static ParallelAgentService<UntypedAgent> parallelBuilder() {
        return parallelAgentBuilder();
    }

    /**
     * @deprecated Use {@link #parallelAgentBuilder(Class)} instead for clarity.
     */
    @Deprecated(forRemoval = false, since = "1.4.0-beta10")
    public static <T> ParallelAgentService<T> parallelBuilder(Class<T> agentServiceClass) {
        return parallelAgentBuilder(agentServiceClass);
    }

    /**
     * @deprecated Use {@link #loopAgentBuilder()} instead for clarity.
     */
    @Deprecated(forRemoval = false, since = "1.4.0-beta10")
    public static LoopAgentService<UntypedAgent> loopBuilder() {
        return loopAgentBuilder();
    }

    /**
     * @deprecated Use {@link #loopAgentBuilder(Class)} instead for clarity.
     */
    @Deprecated(forRemoval = false, since = "1.4.0-beta10")
    public static <T> LoopAgentService<T> loopBuilder(Class<T> agentServiceClass) {
        return loopAgentBuilder(agentServiceClass);
    }

    /**
     * @deprecated Use {@link #conditionalAgentBuilder()} instead for clarity.
     */
    @Deprecated(forRemoval = false, since = "1.4.0-beta10")
    public static ConditionalAgentService<UntypedAgent> conditionalBuilder() {
        return conditionalAgentBuilder();
    }

    /**
     * @deprecated Use {@link #conditionalAgentBuilder(Class)} instead for clarity.
     */
    @Deprecated(forRemoval = false, since = "1.4.0-beta10")
    public static <T> ConditionalAgentService<T> conditionalBuilder(Class<T> agentServiceClass) {
        return conditionalAgentBuilder(agentServiceClass);
    }

    /**
     * @deprecated Use {@link #supervisorAgentBuilder()} instead for clarity.
     */
    @Deprecated(forRemoval = false, since = "1.4.0-beta10")
    public static SupervisorAgentBuilder<SupervisorAgent> supervisorBuilder() {
        return supervisorAgentBuilder();
    }

    /**
     * @deprecated Use {@link #supervisorAgentBuilder(Class)} instead for clarity.
     */
    @Deprecated(forRemoval = false, since = "1.4.0-beta10")
    public static <T> SupervisorAgentBuilder<T> supervisorBuilder(Class<T> agentServiceClass) {
        return supervisorAgentBuilder(agentServiceClass);
    }

    /**
     * @deprecated Use {@link #a2aClientBuilder(String)} instead for clarity.
     */
    @Deprecated(forRemoval = false, since = "1.4.0-beta10")
    public static A2AClientBuilder<UntypedAgent> a2aBuilder(String a2aServerUrl) {
        return A2AService.get().a2aBuilder(a2aServerUrl, UntypedAgent.class);
    }

    /**
     * @deprecated Use {@link #a2aClientBuilder(String, Class)} instead for clarity.
     */
    @Deprecated(forRemoval = false, since = "1.4.0-beta10")
    public static <T> A2AClientBuilder<T> a2aBuilder(String a2aServerUrl, Class<T> agentServiceClass) {
        return A2AService.get().a2aBuilder(a2aServerUrl, agentServiceClass);
    }

    /**
     * Creates an instance of an agentic system defined through the declarative API.
     *
     * @param agentServiceClass the class of the agent service
     */
    public static <T> T createAgenticSystem(Class<T> agentServiceClass) {
        return createAgenticSystem(agentServiceClass, null);
    }

    /**
     * Creates an instance of an agentic system defined through the declarative API and using the provided ChatModel.
     *
     * @param agentServiceClass the class of the agent service
     * @param chatModel         the ChatModel used by default for all agents participating in this agentic system
     */
    public static <T> T createAgenticSystem(Class<T> agentServiceClass, ChatModel chatModel) {
        T agent = createComposedAgent(agentServiceClass, chatModel);

        if (agent == null) {
            throw new IllegalArgumentException("Provided class " + agentServiceClass.getName() + " is not an agent.");
        }

        return agent;
    }

    private static <T> T createComposedAgent(Class<T> agentServiceClass, ChatModel chatModel) {
        Optional<Method> sequenceMethod = getAnnotatedMethodOnClass(agentServiceClass, SequenceAgent.class);
        if (sequenceMethod.isPresent()) {
            return buildSequentialAgent(agentServiceClass, sequenceMethod.get(), chatModel);
        }

        Optional<Method> loopMethod = getAnnotatedMethodOnClass(agentServiceClass, LoopAgent.class);
        if (loopMethod.isPresent()) {
            return buildLoopAgent(agentServiceClass, loopMethod.get(), chatModel);
        }

        Optional<Method> conditionalMethod = getAnnotatedMethodOnClass(agentServiceClass, ConditionalAgent.class);
        if (conditionalMethod.isPresent()) {
            return buildConditionalAgent(agentServiceClass, conditionalMethod.get(), chatModel);
        }

        Optional<Method> parallelMethod = getAnnotatedMethodOnClass(agentServiceClass, ParallelAgent.class);
        if (parallelMethod.isPresent()) {
            return buildParallelAgent(agentServiceClass, parallelMethod.get(), chatModel);
        }

        Optional<Method> supervisorMethod = getAnnotatedMethodOnClass(agentServiceClass, dev.langchain4j.agentic.declarative.SupervisorAgent.class);
        if (supervisorMethod.isPresent()) {
            return buildSupervisorAgent(agentServiceClass, supervisorMethod.get(), chatModel);
        }

        return null;
    }

    private static <T> T buildSequentialAgent(Class<T> agentServiceClass, Method agentMethod, ChatModel chatModel) {
        SequenceAgent sequenceAgent = agentMethod.getAnnotation(SequenceAgent.class);
        var builder = sequentialAgentBuilder(agentServiceClass)
                .subAgents(createSubagents(sequenceAgent.subAgents(), chatModel));

        buildAgentSpecs(agentServiceClass, agentMethod, sequenceAgent.name(), sequenceAgent.description(), sequenceAgent.outputName(), builder);
        buildErrorHandler(agentServiceClass).ifPresent(builder::errorHandler);

        return builder.build();
    }

    private static <T> T buildLoopAgent(Class<T> agentServiceClass, Method agentMethod, ChatModel chatModel) {
        LoopAgent loopAgent = agentMethod.getAnnotation(LoopAgent.class);
        var builder = loopAgentBuilder(agentServiceClass)
                .subAgents(createSubagents(loopAgent.subAgents(), chatModel))
                .maxIterations(loopAgent.maxIterations());

        buildAgentSpecs(agentServiceClass, agentMethod, loopAgent.name(), loopAgent.description(), loopAgent.outputName(), builder);
        buildErrorHandler(agentServiceClass).ifPresent(builder::errorHandler);

        predicateMethod(agentServiceClass, method -> method.isAnnotationPresent(ExitCondition.class))
                .ifPresent(m -> builder.exitCondition(agenticScopePredicate(m)));

        return builder.build();
    }

    private static <T> T buildConditionalAgent(Class<T> agentServiceClass, Method agentMethod, ChatModel chatModel) {
        ConditionalAgent conditionalAgent = agentMethod.getAnnotation(ConditionalAgent.class);
        var builder = conditionalAgentBuilder(agentServiceClass);

        buildAgentSpecs(agentServiceClass, agentMethod, conditionalAgent.name(), conditionalAgent.description(), conditionalAgent.outputName(), builder);
        buildErrorHandler(agentServiceClass).ifPresent(builder::errorHandler);

        for (SubAgent subagent : conditionalAgent.subAgents()) {
            predicateMethod(agentServiceClass, method -> {
                ActivationCondition activationCondition = method.getAnnotation(ActivationCondition.class);
                return activationCondition != null && Arrays.asList(activationCondition.value()).contains(subagent.type());
            })
                    .ifPresent(m -> builder.subAgent(agenticScopePredicate(m), createSubagent(subagent, chatModel)));
        }

        return builder.build();
    }

    private static <T> T buildParallelAgent(Class<T> agentServiceClass, Method agentMethod, ChatModel chatModel) {
        ParallelAgent parallelAgent = agentMethod.getAnnotation(ParallelAgent.class);
        var builder = parallelAgentBuilder(agentServiceClass)
                .subAgents(createSubagents(parallelAgent.subAgents(), chatModel));

        buildAgentSpecs(agentServiceClass, agentMethod, parallelAgent.name(), parallelAgent.description(), parallelAgent.outputName(), builder);
        buildErrorHandler(agentServiceClass).ifPresent(builder::errorHandler);

        selectMethod(agentServiceClass, method -> method.isAnnotationPresent(ParallelExecutor.class) &&
                Executor.class.isAssignableFrom(method.getReturnType()) &&
                method.getParameterCount() == 0)
                .ifPresent(method -> {
                    try {
                        builder.executor((Executor) method.invoke(null));
                    } catch (Exception e) {
                        throw new RuntimeException("Error invoking executor method: " + method.getName(), e);
                    }
                });

        return builder.build();
    }

    private static <T> void buildAgentSpecs(Class<T> agentServiceClass, Method agentMethod, String name, String description, String outputName, WorkflowService<?, ?> builder) {
        if (!isNullOrBlank(name)) {
            builder.name(name);
        } else {
            builder.name(agentMethod.getName());
        }
        if (!isNullOrBlank(description)) {
            builder.description(description);
        }
        if (!isNullOrBlank(outputName)) {
            builder.outputName(outputName);
        }

        selectMethod(agentServiceClass, method -> method.isAnnotationPresent(Output.class))
                .ifPresent(m -> builder.output(agenticScopeFunction(m)));
    }

    private static <T> T buildSupervisorAgent(Class<T> agentServiceClass, Method agentMethod, ChatModel chatModel) {
        dev.langchain4j.agentic.declarative.SupervisorAgent supervisorAgent = agentMethod.getAnnotation(dev.langchain4j.agentic.declarative.SupervisorAgent.class);
        var builder = supervisorAgentBuilder(agentServiceClass)
                .maxAgentsInvocations(supervisorAgent.maxAgentsInvocations())
                .contextGenerationStrategy(supervisorAgent.contextStrategy())
                .responseStrategy(supervisorAgent.responseStrategy())
                .subAgents(createSubagents(supervisorAgent.subAgents(), chatModel));

        if (!isNullOrBlank(supervisorAgent.name())) {
            builder.name(supervisorAgent.name());
        } else {
            builder.name(agentMethod.getName());
        }
        if (!isNullOrBlank(supervisorAgent.description())) {
            builder.description(supervisorAgent.description());
        }
        if (!isNullOrBlank(supervisorAgent.outputName())) {
            builder.outputName(supervisorAgent.outputName());
        }

        selectMethod(agentServiceClass, method -> method.isAnnotationPresent(SupervisorRequest.class) &&
                method.getReturnType() == String.class)
                .ifPresent(m -> builder.requestGenerator(agenticScopeFunction(m)));

        selectMethod(agentServiceClass, method -> method.isAnnotationPresent(ChatModelSupplier.class) &&
                method.getReturnType() == ChatModel.class &&
                method.getParameterCount() == 0)
                .ifPresentOrElse(method -> builder.chatModel((ChatModel) invokeStatic(method)), () -> builder.chatModel(chatModel));

        selectMethod(agentServiceClass, method -> method.isAnnotationPresent(Output.class))
                .ifPresent(m -> builder.output(agenticScopeFunction(m)));

        buildErrorHandler(agentServiceClass).ifPresent(builder::errorHandler);

        return builder.build();
    }

    private static java.util.function.Predicate<dev.langchain4j.agentic.scope.AgenticScope> agenticScopePredicate(Method predicateMethod) {
        return agenticScope -> {
            Object value = agenticScopeFunction(predicateMethod).apply(agenticScope);
            if (value instanceof Boolean b) {
                return b;
            }
            if (value == null) {
                return false;
            }
            return Boolean.parseBoolean(value.toString());
        };
    }

    @SuppressWarnings("unchecked")
    private static <T> Function<dev.langchain4j.agentic.scope.AgenticScope, T> agenticScopeFunction(Method functionMethod) {
        boolean isAgenticScopeArg = functionMethod.getParameterCount() == 1 && functionMethod.getParameterTypes()[0] == dev.langchain4j.agentic.scope.AgenticScope.class;
        return agenticScope -> {
            try {
                Object[] args = isAgenticScopeArg ? new Object[]{agenticScope} : dev.langchain4j.agentic.internal.AgentUtil.methodInvocationArguments(agenticScope, functionMethod);
                return (T) functionMethod.invoke(null, args);
            } catch (Exception e) {
                throw new RuntimeException("Error invoking exit condition method: " + functionMethod.getName(), e);
            }
        };
    }

    private static List<AgentExecutor> createSubagents(SubAgent[] subAgents, ChatModel chatModel) {
        return Stream.of(subAgents)
                .map(subagent -> createSubagent(subagent, chatModel))
                .toList();
    }

    private static AgentExecutor createSubagent(SubAgent subagent, ChatModel chatModel) {
        AgentExecutor agentExecutor = createComposedAgentExecutor(subagent.type(), chatModel);
        if (agentExecutor != null) {
            return agentExecutor;
        }

        AgentBuilder<?> agentBuilder = agentBuilder(subagent.type())
                .outputName(subagent.outputName());

        getAnnotatedMethodOnClass(subagent.type(), ToolsSupplier.class)
                .ifPresent(method -> {
                    checkArguments(method);
                    Object tools = invokeStatic(method);
                    if (tools.getClass().isArray()) {
                        agentBuilder.tools((Object[]) tools);
                    } else {
                        agentBuilder.tools(tools);
                    }
                });

        getAnnotatedMethodOnClass(subagent.type(), ToolProviderSupplier.class)
                .ifPresent(method -> {
                    checkArguments(method);
                    checkReturnType(method, ToolProvider.class);
                    agentBuilder.toolProvider(invokeStatic(method));
                });

        getAnnotatedMethodOnClass(subagent.type(), ContentRetrieverSupplier.class)
                .ifPresent(method -> {
                    checkArguments(method);
                    checkReturnType(method, ContentRetriever.class);
                    agentBuilder.contentRetriever(invokeStatic(method));
                });

        getAnnotatedMethodOnClass(subagent.type(), RetrievalAugmentorSupplier.class)
                .ifPresent(method -> {
                    checkArguments(method);
                    checkReturnType(method, RetrievalAugmentor.class);
                    agentBuilder.retrievalAugmentor(invokeStatic(method));
                });

        getAnnotatedMethodOnClass(subagent.type(), ChatMemoryProviderSupplier.class)
                .ifPresent(method -> {
                    checkArguments(method, Object.class);
                    checkReturnType(method, ChatMemory.class);
                    agentBuilder.chatMemoryProvider(memoryId -> invokeStatic(method, memoryId));
                });

        getAnnotatedMethodOnClass(subagent.type(), ChatMemorySupplier.class)
                .ifPresent(method -> {
                    checkArguments(method);
                    checkReturnType(method, ChatMemory.class);
                    agentBuilder.chatMemory(invokeStatic(method));
                });

        getAnnotatedMethodOnClass(subagent.type(), ChatModelSupplier.class)
                .ifPresentOrElse(method -> {
                            checkArguments(method);
                            checkReturnType(method, ChatModel.class);
                            agentBuilder.chatModel(invokeStatic(method));
                        },
                        () -> {
                            if (chatModel == null) {
                                throw new IllegalArgumentException("ChatModel not provided for subagent " + subagent.type().getName() +
                                        ". Please provide a ChatModel either through the @ChatModelSupplier annotation on a static method " +
                                        "or through the parent agent's chatModel parameter.");
                            }
                            agentBuilder.chatModel(chatModel);
                        });

        if (subagent.summarizedContext() != null && subagent.summarizedContext().length > 0) {
            agentBuilder.summarizedContext(subagent.summarizedContext());
        }

        return agentToExecutor((AgentSpecification) agentBuilder.build());
    }

    @SuppressWarnings("unchecked")
    private static <T> T invokeStatic(Method method, Object... args) {
        try {
            return (T) method.invoke(null, args);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    private static void checkArguments(Method method, Class<?>... expected) {
        Class<?>[] actual = method.getParameterTypes();
        if (actual.length != expected.length) {
            throw new IllegalArgumentException("Method " + method + " must have " + expected.length + " arguments: " + Arrays.toString(expected));
        }
        for (int i = 0; i < expected.length; i++) {
            if (!expected[i].isAssignableFrom(actual[i])) {
                throw new IllegalArgumentException("Method " + method + " argument " + (i + 1) + " must be of type " + expected[i].getName());
            }
        }
    }

    private static void checkReturnType(Method method, Class<?> expected) {
        // Correct logic: the method's return type must be assignable to the expected type.
        if (!expected.isAssignableFrom(method.getReturnType())) {
            throw new IllegalArgumentException("Method " + method + " must return " + expected.getName());
        }
    }

    private static AgentExecutor createComposedAgentExecutor(Class<?> agentServiceClass, ChatModel chatModel) {
        Optional<Method> sequenceMethod = getAnnotatedMethodOnClass(agentServiceClass, SequenceAgent.class);
        if (sequenceMethod.isPresent()) {
            Method method = sequenceMethod.get();
            AgentSpecification agent = (AgentSpecification) buildSequentialAgent(agentServiceClass, method, chatModel);
            return new AgentExecutor(AgentInvoker.fromMethod(agent, method), agent);
        }

        Optional<Method> loopMethod = getAnnotatedMethodOnClass(agentServiceClass, LoopAgent.class);
        if (loopMethod.isPresent()) {
            Method method = loopMethod.get();
            AgentSpecification agent = (AgentSpecification) buildLoopAgent(agentServiceClass, method, chatModel);
            return new AgentExecutor(AgentInvoker.fromMethod(agent, method), agent);
        }

        Optional<Method> conditionalMethod = getAnnotatedMethodOnClass(agentServiceClass, ConditionalAgent.class);
        if (conditionalMethod.isPresent()) {
            Method method = conditionalMethod.get();
            AgentSpecification agent = (AgentSpecification) buildConditionalAgent(agentServiceClass, method, chatModel);
            return new AgentExecutor(AgentInvoker.fromMethod(agent, method), agent);
        }

        Optional<Method> parallelMethod = getAnnotatedMethodOnClass(agentServiceClass, ParallelAgent.class);
        if (parallelMethod.isPresent()) {
            Method method = parallelMethod.get();
            AgentSpecification agent = (AgentSpecification) buildParallelAgent(agentServiceClass, method, chatModel);
            return new AgentExecutor(AgentInvoker.fromMethod(agent, method), agent);
        }

        Optional<Method> supervisorMethod = getAnnotatedMethodOnClass(agentServiceClass, dev.langchain4j.agentic.declarative.SupervisorAgent.class);
        if (supervisorMethod.isPresent()) {
            Method method = supervisorMethod.get();
            AgentSpecification agent = (AgentSpecification) buildSupervisorAgent(agentServiceClass, method, chatModel);
            return new AgentExecutor(AgentInvoker.fromMethod(agent, method), agent);
        }

        return null;
    }

    private static <T> Optional<Function<ErrorContext, ErrorRecoveryResult>> buildErrorHandler(Class<T> agentServiceClass) {
        return selectMethod(agentServiceClass, m -> m.isAnnotationPresent(ErrorHandler.class))
                .map(m -> (Function<ErrorContext, ErrorRecoveryResult>) ec -> invokeStatic(m, ec));
    }

    private static Optional<Method> predicateMethod(Class<?> agentServiceClass, Predicate<Method> methodSelector) {
        return selectMethod(agentServiceClass, methodSelector.and(m -> (m.getReturnType() == boolean.class || m.getReturnType() == Boolean.class)));
    }

    private static Optional<Method> selectMethod(Class<?> agentServiceClass, Predicate<Method> methodSelector) {
        for (Method m : agentServiceClass.getMethods()) {
            if (methodSelector.test(m) && Modifier.isStatic(m.getModifiers())) {
                return Optional.of(m);
            }
        }
        return Optional.empty();
    }
}
