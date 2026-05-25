// Parallel Processing Pattern: evaluates strategies concurrently.
package com.example.compliance.service.impl;

import com.example.compliance.model.RuleContext;
import com.example.compliance.model.Violation;
import com.example.compliance.rules.factory.RuleFactory;
import com.example.compliance.service.RuleEngine;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParallelRuleEngine implements RuleEngine {

    private final RuleFactory ruleFactory;

    public ParallelRuleEngine(
            RuleFactory ruleFactory) {

        this.ruleFactory = ruleFactory;
    }

    @Override
    public List<Violation> evaluate(
            RuleContext context) {

        return ruleFactory.getAllRules()
                .parallelStream()
                .map(rule -> rule.evaluate(context))
                .filter(result -> !result.passed())
                .map(result -> result.violation())
                .toList();
    }
}