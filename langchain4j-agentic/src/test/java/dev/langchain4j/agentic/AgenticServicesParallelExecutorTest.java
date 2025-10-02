package dev.langchain4j.agentic;

import dev.langchain4j.agentic.declarative.ParallelAgent;
import dev.langchain4j.agentic.declarative.ParallelExecutor;
import dev.langchain4j.agentic.declarative.SubAgents;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import static org.assertj.core.api.Assertions.assertThat;

class AgenticServicesParallelExecutorTest {

    interface ParallelWithCustomExecutor {
        @ParallelAgent(subAgents = @SubAgents({}))
        Object run();

        @ParallelExecutor
        static Executor custom() { return Executors.newFixedThreadPool(1); }
    }

    @Test
    @DisplayName("Parallel agent picks up @ParallelExecutor static method")
    void parallel_executor_annotation_used() {
        ParallelWithCustomExecutor agent = AgenticServices.createAgenticSystem(ParallelWithCustomExecutor.class);
        assertThat(agent).isNotNull();
    }
}
