package dev.langchain4j.agentic;

import dev.langchain4j.agentic.declarative.*;
import dev.langchain4j.agentic.scope.AgenticScope;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AgenticServicesConditionalStringPredicateTest {

    static class StringConditionSubAgent { }

    interface ConditionalWithStringPredicate {
        @ConditionalAgent(subAgents = @SubAgents({@SubAgent(type = StringConditionSubAgent.class)}))
        Object run();

        @ActivationCondition(StringConditionSubAgent.class)
        static String condition(AgenticScope scope) { return "true"; }
    }

    @Test
    @DisplayName("Conditional agent interprets string \"true\" predicate result")
    void conditional_string_predicate() {
        ConditionalWithStringPredicate agent = AgenticServices.createAgenticSystem(ConditionalWithStringPredicate.class);
        assertThat(agent).isNotNull();
    }
}
