// Strategy Pattern: each rule provides its own evaluation algorithm.
package com.example.compliance.rules;

import com.example.compliance.model.RuleContext;
import com.example.compliance.model.RuleEvaluationResult;

public interface ComplianceRule {

    RuleEvaluationResult evaluate(RuleContext context);

    RuleType getRuleType();
}