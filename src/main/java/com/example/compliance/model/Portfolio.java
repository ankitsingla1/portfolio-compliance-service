package com.example.compliance.model;

import java.util.List;

public record Portfolio(
        String portfolioId,
        List<Holding> holdings) {
}