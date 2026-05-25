package com.example.compliance;

import com.example.compliance.model.*;
        import com.example.compliance.rules.ComplianceRule;
import com.example.compliance.rules.factory.RuleFactory;
import com.example.compliance.service.impl.ParallelRuleEngine;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
        import static org.mockito.Mockito.*;

/**
 * Unit test for ParallelRuleEngine.
 *
 * Design pattern under test:
 * - Strategy Pattern: ComplianceRule implementations encapsulate rule behavior.
 * - Factory Pattern: RuleFactory supplies rule strategies.
 *
 * This test isolates RuleEngine behavior and mocks rule implementations.
 */
@ExtendWith(MockitoExtension.class)
class RuleEngineTest {

    @Mock
    private RuleFactory ruleFactory;

    @Mock
    private ComplianceRule rule1;

    @Mock
    private ComplianceRule rule2;

    @InjectMocks
    private ParallelRuleEngine ruleEngine;

    private RuleContext context;

    @BeforeEach
    void setup() {
        Holding h1 = new Holding(
                "SEC001",
                BigDecimal.valueOf(10),
                BigDecimal.valueOf(100));

        Portfolio portfolio = new Portfolio(
                "P001",
                List.of(h1));

        context = new RuleContext(portfolio);
    }

    @Test
    void shouldReturnEmptyViolationListWhenAllRulesPass() {

        when(ruleFactory.getAllRules())
                .thenReturn(List.of(rule1, rule2));

        when(rule1.evaluate(context))
                .thenReturn(RuleEvaluationResult.success());

        when(rule2.evaluate(context))
                .thenReturn(RuleEvaluationResult.success());

        List<Violation> result = ruleEngine.evaluate(context);

        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(rule1, times(1)).evaluate(context);
        verify(rule2, times(1)).evaluate(context);
    }

    @Test
    void shouldReturnViolationWhenRuleFails() {

        Violation violation = new Violation(
                "MAX_WEIGHT",
                "Security weight exceeded",
                Map.of(
                        "securityId", "SEC001",
                        "limit", 10,
                        "actual", 15
                )
        );

        when(ruleFactory.getAllRules())
                .thenReturn(List.of(rule1));

        when(rule1.evaluate(context))
                .thenReturn(
                        RuleEvaluationResult.failure(violation)
                );

        List<Violation> result = ruleEngine.evaluate(context);

        assertEquals(1, result.size());
        assertEquals("MAX_WEIGHT", result.get(0).ruleName());
        assertEquals(
                "Security weight exceeded",
                result.get(0).message()
        );

        verify(rule1, times(1)).evaluate(context);
    }
}

