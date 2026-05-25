package com.example.compliance.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record HoldingRequest(

        @NotBlank
        String securityId,

        @NotNull
        BigDecimal quantity,

        @NotNull
        BigDecimal price
) {
}