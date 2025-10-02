package dev.langchain4j.agentic;

import dev.langchain4j.agentic.declarative.ParallelAgent;
import dev.langchain4j.agentic.declarative.SubAgents;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class AgenticServicesParallelCompositeTest {
    interface ParallelCompositeAgent {
        @ParallelAgent(subAgents = @SubAgents({}))
        Object run();
    }

    @Test
    @DisplayName("parallel composite agent builds via createAgenticSystem")
    void builds_parallel_composite() {
        ParallelCompositeAgent agent = AgenticServices.createAgenticSystem(ParallelCompositeAgent.class);
        assertThat(agent).isNotNull();
    }
}
