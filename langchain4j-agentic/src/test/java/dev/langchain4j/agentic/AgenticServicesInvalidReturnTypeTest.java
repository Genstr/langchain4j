package dev.langchain4j.agentic;

import dev.langchain4j.agentic.declarative.SequenceAgent;
import dev.langchain4j.agentic.declarative.SubAgent;
import dev.langchain4j.agentic.declarative.SubAgents;
import dev.langchain4j.agentic.declarative.ChatModelSupplier;
import dev.langchain4j.model.chat.ChatModel;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Verifies that an invalid @ChatModelSupplier return type triggers an IllegalArgumentException
 * through the new builder pathways (coverage for checkReturnType branch).
 */
class AgenticServicesInvalidReturnTypeTest {

    static class BadSubAgent {
        @ChatModelSupplier
        static String notAChatModel() { // invalid return type
            return "oops";
        }
    }

    interface BadCompositeAgent {
        @SequenceAgent(subAgents = @SubAgents(value = { @SubAgent(type = BadSubAgent.class) }))
        Object run();
    }

    @Test
    void invalid_chat_model_supplier_throws() {
        assertThatThrownBy(() -> AgenticServices.createAgenticSystem(BadCompositeAgent.class))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must return")
                .hasMessageContaining(ChatModel.class.getName());
    }
}
