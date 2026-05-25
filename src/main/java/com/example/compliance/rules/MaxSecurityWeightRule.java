package com.example.compliance.rules;

import com.example.compliance.config.RuleConfiguration;
import com.example.compliance.model.RuleContext;
import com.example.compliance.model.RuleEvaluationResult;
import com.example.compliance.model.Violation;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Map;

@Component
public class MaxSecurityWeightRule
        implements ComplianceRule {

    private final RuleConfiguration configuration;

    public MaxSecurityWeightRule(
            RuleConfiguration configuration) {

        this.configuration = configuration;
    }

    @Override
    public RuleEvaluationResult evaluate(
            RuleContext context) {

        BigDecimal limit =
                configuration.getMaxSecurityWeight();

        return context.getSecurityWeights()
                .entrySet()
                .stream()
                .filter(entry ->
                        entry.getValue()
                                .compareTo(limit) > 0)
                .findFirst()
                .map(entry ->
                        RuleEvaluationResult.failure(
                                Violation.builder()
                                        .ruleName(getRuleType().name())
                                        .message("Security exceeded allowed weight")
                                        .metadata(Map.of(
                                                "security", entry.getKey(),
                                                "actualWeight", entry.getValue(),
                                                "allowedWeight", limit
                                        ))
                                        .build()
                        ))
                .orElse(RuleEvaluationResult.success());
    }

    @Override
    public RuleType getRuleType() {
        return RuleType.MAX_SECURITY_WEIGHT;
    }
}