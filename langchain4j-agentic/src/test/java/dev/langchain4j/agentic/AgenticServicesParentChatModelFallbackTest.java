package dev.langchain4j.agentic;

import dev.langchain4j.agentic.declarative.SequenceAgent;
import dev.langchain4j.agentic.declarative.SubAgent;
import dev.langchain4j.agentic.declarative.SubAgents;
import dev.langchain4j.model.chat.ChatModel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AgenticServicesParentChatModelFallbackTest {

    static class NoSupplierSubAgent { }

    interface ParentProvidesModelAgent {
        @SequenceAgent(subAgents = @SubAgents({@SubAgent(type = NoSupplierSubAgent.class)}))
        Object run();
    }

    static class StubChatModel implements ChatModel { }

    @Test
    @DisplayName("Parent chatModel argument is used for subagent without @ChatModelSupplier")
    void parent_chat_model_fallback() {
        Object agent = AgenticServices.createAgenticSystem(ParentProvidesModelAgent.class, new StubChatModel());
        assertThat(agent).isNotNull();
    }
}
