// Factory Pattern: central registry/creation point for rule implementations.
package com.example.compliance.rules.factory;

import com.example.compliance.rules.ComplianceRule;
import com.example.compliance.rules.RuleType;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class RuleFactory {

    private final Map<RuleType, ComplianceRule> ruleMap;

    public RuleFactory(List<ComplianceRule> rules) {

        this.ruleMap = rules.stream()
                .collect(Collectors.toMap(
                        ComplianceRule::getRuleType,
                        Function.identity()
                ));
    }

    public ComplianceRule getRule(
            RuleType ruleType) {

        return ruleMap.get(ruleType);
    }

    public List<ComplianceRule> getAllRules() {
        return ruleMap.values().stream().toList();
    }
}