package dev.langchain4j.agentic;

import dev.langchain4j.agentic.declarative.SupervisorAgent;
import dev.langchain4j.agentic.declarative.SubAgents;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AgenticServicesSupervisorBuilderTest {

    interface SimpleSupervisor {
        @SupervisorAgent(subAgents = @SubAgents({}))
        String run();
    }

    @Test
    @DisplayName("supervisorAgentBuilder builds via declarative API")
    void supervisor_agent_builds() {
        SimpleSupervisor agent = AgenticServices.createAgenticSystem(SimpleSupervisor.class);
        assertThat(agent).isNotNull();
    }
}
