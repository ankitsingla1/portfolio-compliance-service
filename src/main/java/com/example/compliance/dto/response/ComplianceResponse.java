package com.example.compliance.dto.response;

import com.example.compliance.model.Violation;

import java.util.List;

public record ComplianceResponse(
        String portfolioId,
        boolean compliant,
        List<Violation> violations) {
}