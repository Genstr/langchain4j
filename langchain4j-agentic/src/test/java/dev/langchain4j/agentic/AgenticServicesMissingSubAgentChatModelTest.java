package dev.langchain4j.agentic;

import dev.langchain4j.agentic.declarative.SequenceAgent;
import dev.langchain4j.agentic.declarative.SubAgent;
import dev.langchain4j.agentic.declarative.SubAgents;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AgenticServicesMissingSubAgentChatModelTest {

    static class ChatModelLessSubAgent { }

    interface CompositeWithoutChatModelSupplier {
        @SequenceAgent(subAgents = @SubAgents({@SubAgent(type = ChatModelLessSubAgent.class)}))
        Object run();
    }

    @Test
    @DisplayName("missing chat model for subagent without supplier throws")
    void missing_chat_model_for_subagent_throws() {
        assertThatThrownBy(() -> AgenticServices.createAgenticSystem(CompositeWithoutChatModelSupplier.class))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("ChatModel not provided");
    }
}
