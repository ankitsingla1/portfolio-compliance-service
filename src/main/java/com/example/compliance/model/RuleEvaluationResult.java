package com.example.compliance.model;

public record RuleEvaluationResult(
        boolean passed,
        Violation violation) {

    public static RuleEvaluationResult success() {
        return new RuleEvaluationResult(true, null);
    }

    public static RuleEvaluationResult failure(
            Violation violation) {

        return new RuleEvaluationResult(false, violation);
    }
}