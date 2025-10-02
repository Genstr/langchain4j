package dev.langchain4j.agentic;

import dev.langchain4j.agentic.declarative.SequenceAgent;
import dev.langchain4j.agentic.declarative.SubAgent;
import dev.langchain4j.agentic.declarative.SubAgents;
import dev.langchain4j.agentic.declarative.ChatModelSupplier;
import dev.langchain4j.model.chat.ChatModel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AgenticServicesValidChatModelSupplierTest {

    static class StubChatModel implements ChatModel { }

    static class GoodSubAgent {
        @ChatModelSupplier
        static ChatModel model() { return new StubChatModel(); }
    }

    interface GoodCompositeAgent {
        @SequenceAgent(subAgents = @SubAgents({@SubAgent(type = GoodSubAgent.class)}))
        Object run();
    }

    @Test
    @DisplayName("valid ChatModelSupplier is accepted and agent builds")
    void valid_chat_model_supplier() {
        GoodCompositeAgent agent = AgenticServices.createAgenticSystem(GoodCompositeAgent.class);
        assertThat(agent).isNotNull();
    }
}
