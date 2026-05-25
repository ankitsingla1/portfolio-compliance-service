package com.example.compliance.model;

import lombok.Builder;

import java.util.Map;

@Builder
public record Violation(
        String ruleName,
        String message,
        Map<String, Object> metadata) {
}