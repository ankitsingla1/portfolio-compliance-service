package com.example.compliance.service;

import com.example.compliance.dto.request.PortfolioRequest;
import com.example.compliance.dto.response.ComplianceResponse;

public interface ComplianceService {

    ComplianceResponse validate(
            PortfolioRequest request);
}