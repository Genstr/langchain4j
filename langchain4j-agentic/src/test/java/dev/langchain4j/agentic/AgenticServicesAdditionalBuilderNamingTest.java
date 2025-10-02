package dev.langchain4j.agentic;

import dev.langchain4j.agentic.supervisor.SupervisorAgentBuilder;
import dev.langchain4j.agentic.workflow.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Additional coverage for new vs deprecated builder factory methods added in issue #3528.
 */
class AgenticServicesAdditionalBuilderNamingTest {

    @Test
    @DisplayName("supervisorAgentBuilder() matches deprecated supervisorBuilder() implementation class")
    void supervisor_builder_new_and_old_return_same_type() {
        SupervisorAgentBuilder<?> newer = AgenticServices.supervisorAgentBuilder();
        SupervisorAgentBuilder<?> older = AgenticServices.supervisorBuilder();
        assertThat(newer).isNotNull();
        assertThat(older).isNotNull();
        assertThat(newer.getClass()).isEqualTo(older.getClass());
    }

    @Test
    @DisplayName("a2aClientBuilder(url) matches deprecated a2aBuilder(url) implementation class")
    void a2a_builder_new_and_old_return_same_type() {
        var newer = AgenticServices.a2aClientBuilder("http://localhost:12345");
        var older = AgenticServices.a2aBuilder("http://localhost:12345");
        assertThat(newer).isNotNull();
        assertThat(older).isNotNull();
        assertThat(newer.getClass()).isEqualTo(older.getClass());
    }
}
