package com.example.compliance.rules;

import com.example.compliance.config.RuleConfiguration;
import com.example.compliance.model.RuleContext;
import com.example.compliance.model.RuleEvaluationResult;
import com.example.compliance.model.Violation;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class RestrictedSecurityRule
        implements ComplianceRule {

    private final RuleConfiguration configuration;

    public RestrictedSecurityRule(
            RuleConfiguration configuration) {

        this.configuration = configuration;
    }

    @Override
    public RuleEvaluationResult evaluate(
            RuleContext context) {

        return context.getPortfolio()
                .holdings()
                .stream()
                .filter(h -> configuration
                        .getRestrictedSecurities()
                        .contains(h.securityId()))
                .findFirst()
                .map(h ->
                        RuleEvaluationResult.failure(
                                Violation.builder()
                                        .ruleName(getRuleType().name())
                                        .message("Restricted security found")
                                        .metadata(Map.of(
                                                "security", h.securityId()
                                        ))
                                        .build()
                        ))
                .orElse(RuleEvaluationResult.success());
    }

    @Override
    public RuleType getRuleType() {
        return RuleType.RESTRICTED_SECURITY;
    }
}