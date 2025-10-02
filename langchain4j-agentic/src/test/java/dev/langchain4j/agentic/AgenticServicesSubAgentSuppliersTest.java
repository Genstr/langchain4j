package dev.langchain4j.agentic;

import dev.langchain4j.agentic.declarative.*;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.rag.RetrievalAugmentor;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.service.tool.ToolProvider;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class AgenticServicesSubAgentSuppliersTest {

    static class DummyChatModel implements ChatModel { }
    static class DummyContentRetriever implements ContentRetriever { }
    static class DummyRetrievalAugmentor implements RetrievalAugmentor { }
    static class DummyToolProvider implements ToolProvider { }
    static class DummyChatMemory implements ChatMemory {
        @Override public Object id() { return "id"; }
        @Override public void add(dev.langchain4j.data.message.ChatMessage message) { }
        @Override public List<dev.langchain4j.data.message.ChatMessage> messages() { return List.of(); }
        @Override public void clear() { }
    }

    static class RichSubAgent {
        @ToolsSupplier static Object[] tools() { return new Object[]{ new Object() }; }
        @ToolProviderSupplier static ToolProvider tp() { return new DummyToolProvider(); }
        @ContentRetrieverSupplier static ContentRetriever cr() { return new DummyContentRetriever(); }
        @RetrievalAugmentorSupplier static RetrievalAugmentor ra() { return new DummyRetrievalAugmentor(); }
        @ChatMemoryProviderSupplier static ChatMemory chatMemoryProvider(Object id) { return new DummyChatMemory(); }
        @ChatMemorySupplier static ChatMemory cm() { return new DummyChatMemory(); }
        @ChatModelSupplier static ChatModel model() { return new DummyChatModel(); }
        @Output static Object output() { return "out"; }
    }

    interface CompositeWithRichSubAgent {
        @SequenceAgent(subAgents = @SubAgents({@SubAgent(type = RichSubAgent.class, outputName = "richOut")}))
        Object run();
    }

    @Test
    void builds_composite_with_all_subagent_suppliers() {
        CompositeWithRichSubAgent agent = AgenticServices.createAgenticSystem(CompositeWithRichSubAgent.class);
        assertThat(agent).isNotNull();
    }
}

