package com.example.compliance.model;

import java.math.BigDecimal;

public record Holding(
        String securityId,
        BigDecimal quantity,
        BigDecimal price) {

    public BigDecimal marketValue() {
        return quantity.multiply(price);
    }
}