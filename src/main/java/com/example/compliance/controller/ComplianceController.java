package com.example.compliance.controller;

import com.example.compliance.dto.request.PortfolioRequest;
import com.example.compliance.dto.response.ComplianceResponse;
import com.example.compliance.service.ComplianceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/compliance")
public class ComplianceController {

    private final ComplianceService complianceService;

    public ComplianceController(
            ComplianceService complianceService) {

        this.complianceService = complianceService;
    }

    @PostMapping("/validate")
    @ResponseStatus(HttpStatus.OK)
    public ComplianceResponse validate(
            @Valid @RequestBody PortfolioRequest request) {

        return complianceService.validate(request);
    }
}