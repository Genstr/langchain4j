package dev.langchain4j.agentic;

import dev.langchain4j.agentic.agent.ErrorContext;
import dev.langchain4j.agentic.agent.ErrorRecoveryResult;
import dev.langchain4j.agentic.declarative.SequenceAgent;
import dev.langchain4j.agentic.declarative.SubAgents;
import dev.langchain4j.agentic.declarative.ErrorHandler;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AgenticServicesErrorHandlerTest {

    interface SeqAgentWithErrorHandler {
        @SequenceAgent(subAgents = @SubAgents({}))
        String run();

        @ErrorHandler
        static ErrorRecoveryResult handle(ErrorContext ctx) {
            return ErrorRecoveryResult.retry("retry");
        }
    }

    @Test
    @DisplayName("error handler static method is discovered and agent builds")
    void builds_agent_with_error_handler() {
        SeqAgentWithErrorHandler agent = AgenticServices.createAgenticSystem(SeqAgentWithErrorHandler.class);
        assertThat(agent).isNotNull();
    }
}
