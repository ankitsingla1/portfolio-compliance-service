package com.example.compliance.service.impl;

import com.example.compliance.dto.request.PortfolioRequest;
import com.example.compliance.dto.response.ComplianceResponse;
import com.example.compliance.mapper.PortfolioMapper;
import com.example.compliance.model.Portfolio;
import com.example.compliance.model.RuleContext;
import com.example.compliance.model.Violation;
import com.example.compliance.service.ComplianceService;
import com.example.compliance.service.RuleEngine;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComplianceServiceImpl
        implements ComplianceService {

    private final RuleEngine ruleEngine;

    public ComplianceServiceImpl(
            RuleEngine ruleEngine) {

        this.ruleEngine = ruleEngine;
    }

    @Override
    public ComplianceResponse validate(
            PortfolioRequest request) {

        Portfolio portfolio =
                PortfolioMapper.toDomain(request);

        RuleContext context =
                new RuleContext(portfolio);

        List<Violation> violations =
                ruleEngine.evaluate(context);

        return new ComplianceResponse(
                portfolio.portfolioId(),
                violations.isEmpty(),
                violations
        );
    }
}