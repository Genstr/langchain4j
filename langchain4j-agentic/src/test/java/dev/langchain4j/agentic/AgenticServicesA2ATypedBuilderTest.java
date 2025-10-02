package dev.langchain4j.agentic;

import dev.langchain4j.agentic.internal.A2AClientBuilder;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AgenticServicesA2ATypedBuilderTest {

    interface DummyAgent { }

    @Test
    @DisplayName("typed a2aClientBuilder returns same impl as deprecated a2aBuilder(Class)")
    void typed_a2a_client_builder_equivalence() {
        A2AClientBuilder<DummyAgent> newer = AgenticServices.a2aClientBuilder("http://localhost:8080", DummyAgent.class);
        A2AClientBuilder<DummyAgent> older = AgenticServices.a2aBuilder("http://localhost:8080", DummyAgent.class);
        assertThat(newer).isNotNull();
        assertThat(older).isNotNull();
        assertThat(newer.getClass()).isEqualTo(older.getClass());
    }
}
