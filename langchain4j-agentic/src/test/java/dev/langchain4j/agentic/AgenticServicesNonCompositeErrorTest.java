package dev.langchain4j.agentic;

import dev.langchain4j.agentic.declarative.Agent;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AgenticServicesNonCompositeErrorTest {

    interface SimpleAgent { @Agent String ask(String q); }

    @Test
    @DisplayName("createAgenticSystem throws for non composite agent interface")
    void non_composite_agent_throws() {
        assertThatThrownBy(() -> AgenticServices.createAgenticSystem(SimpleAgent.class))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("is not an agent");
    }
}
