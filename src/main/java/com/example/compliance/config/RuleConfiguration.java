package com.example.compliance.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "compliance.rules")
public class RuleConfiguration {

    private BigDecimal maxSecurityWeight;
    private Integer maxHoldings;
    private List<String> restrictedSecurities;
}