package com.example.compliance.mapper;

import com.example.compliance.dto.request.HoldingRequest;
import com.example.compliance.dto.request.PortfolioRequest;
import com.example.compliance.model.Holding;
import com.example.compliance.model.Portfolio;

public final class PortfolioMapper {

    private PortfolioMapper() {
    }

    public static Portfolio toDomain(
            PortfolioRequest request) {

        return new Portfolio(
                request.portfolioId(),
                request.holdings()
                        .stream()
                        .map(PortfolioMapper::toHolding)
                        .toList()
        );
    }

    private static Holding toHolding(
            HoldingRequest request) {

        return new Holding(
                request.securityId(),
                request.quantity(),
                request.price()
        );
    }
}