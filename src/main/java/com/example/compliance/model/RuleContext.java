package com.example.compliance.model;

import lombok.Getter;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;
import java.util.stream.Collectors;

@Getter
public class RuleContext {

    private final Portfolio portfolio;
    private final BigDecimal totalMarketValue;
    private final Map<String, BigDecimal> securityWeights;

    public RuleContext(Portfolio portfolio) {

        this.portfolio = portfolio;

        this.totalMarketValue = portfolio.holdings()
                .stream()
                .map(Holding::marketValue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        this.securityWeights = portfolio.holdings()
                .stream()
                .collect(Collectors.toMap(
                        Holding::securityId,
                        h -> h.marketValue()
                                .multiply(BigDecimal.valueOf(100))
                                .divide(totalMarketValue, 2, RoundingMode.HALF_UP)
                ));
    }
}