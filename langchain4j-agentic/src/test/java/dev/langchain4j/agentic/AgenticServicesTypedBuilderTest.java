package dev.langchain4j.agentic;

import dev.langchain4j.agentic.supervisor.SupervisorAgentBuilder;
import dev.langchain4j.agentic.workflow.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AgenticServicesTypedBuilderTest {

    @Test
    @DisplayName("typed sequentialAgentBuilder vs deprecated sequenceBuilder(Class)")
    void typed_sequential_builder_equivalence() {
        var newer = AgenticServices.sequentialAgentBuilder(Agents.RouterAgent.class);
        var older = AgenticServices.sequenceBuilder(Agents.RouterAgent.class);
        assertThat(newer).isNotNull();
        assertThat(older).isNotNull();
        assertThat(newer.getClass()).isEqualTo(older.getClass());
        // build proxy to ensure builder works
        Object proxy = newer.name("router").build();
        assertThat(proxy).isInstanceOf(Agents.RouterAgent.class);
    }

    @Test
    @DisplayName("typed parallelAgentBuilder vs deprecated parallelBuilder(Class)")
    void typed_parallel_builder_equivalence() {
        var newer = AgenticServices.parallelAgentBuilder(Agents.RouterAgent.class);
        var older = AgenticServices.parallelBuilder(Agents.RouterAgent.class);
        assertThat(newer.getClass()).isEqualTo(older.getClass());
        Object proxy = newer.name("router").build();
        assertThat(proxy).isInstanceOf(Agents.RouterAgent.class);
    }

    @Test
    @DisplayName("typed loopAgentBuilder vs deprecated loopBuilder(Class)")
    void typed_loop_builder_equivalence() {
        var newer = AgenticServices.loopAgentBuilder(Agents.RouterAgent.class);
        var older = AgenticServices.loopBuilder(Agents.RouterAgent.class);
        assertThat(newer.getClass()).isEqualTo(older.getClass());
        Object proxy = newer.name("router").build();
        assertThat(proxy).isInstanceOf(Agents.RouterAgent.class);
    }

    @Test
    @DisplayName("typed conditionalAgentBuilder vs deprecated conditionalBuilder(Class)")
    void typed_conditional_builder_equivalence() {
        var newer = AgenticServices.conditionalAgentBuilder(Agents.RouterAgent.class);
        var older = AgenticServices.conditionalBuilder(Agents.RouterAgent.class);
        assertThat(newer.getClass()).isEqualTo(older.getClass());
        Object proxy = newer.name("router").build();
        assertThat(proxy).isInstanceOf(Agents.RouterAgent.class);
    }

    @Test
    @DisplayName("typed supervisorAgentBuilder vs deprecated supervisorBuilder(Class)")
    void typed_supervisor_builder_equivalence() {
        SupervisorAgentBuilder<Agents.RouterAgent> newer = AgenticServices.supervisorAgentBuilder(Agents.RouterAgent.class);
        SupervisorAgentBuilder<Agents.RouterAgent> older = AgenticServices.supervisorBuilder(Agents.RouterAgent.class);
        assertThat(newer.getClass()).isEqualTo(older.getClass());
    }

    @Test
    @DisplayName("typed a2aClientBuilder vs deprecated a2aBuilder(Class)")
    void typed_a2a_builder_equivalence() {
        var newer = AgenticServices.a2aClientBuilder("http://localhost:9999", Agents.RouterAgent.class);
        var older = AgenticServices.a2aBuilder("http://localhost:9999", Agents.RouterAgent.class);
        assertThat(newer.getClass()).isEqualTo(older.getClass());
    }
}
