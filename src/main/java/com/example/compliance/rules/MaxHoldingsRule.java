package com.example.compliance.rules;

import com.example.compliance.config.RuleConfiguration;
import com.example.compliance.model.RuleContext;
import com.example.compliance.model.RuleEvaluationResult;
import com.example.compliance.model.Violation;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class MaxHoldingsRule
        implements ComplianceRule {

    private final RuleConfiguration configuration;

    public MaxHoldingsRule(
            RuleConfiguration configuration) {

        this.configuration = configuration;
    }

    @Override
    public RuleEvaluationResult evaluate(
            RuleContext context) {

        long holdings =
                context.getPortfolio()
                        .holdings()
                        .stream()
                        .map(h -> h.securityId())
                        .distinct()
                        .count();

        if (holdings > configuration.getMaxHoldings()) {

            return RuleEvaluationResult.failure(
                    Violation.builder()
                            .ruleName(getRuleType().name())
                            .message("Portfolio exceeded max holdings")
                            .metadata(Map.of(
                                    "actual", holdings,
                                    "allowed", configuration.getMaxHoldings()
                            ))
                            .build()
            );
        }

        return RuleEvaluationResult.success();
    }

    @Override
    public RuleType getRuleType() {
        return RuleType.MAX_HOLDINGS;
    }
}