package com.krasimirkolchev.apicommon.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ConversionRequest(
        @NotBlank(message = "From Currency is required")
        String fromCurrency,
        @NotBlank(message = "To Currency is required")
        String toCurrency,
        @NotNull(message = "Amount is required")
        @Min(value = 0, message = "Amount must be positive")
        BigDecimal amount
) {
}

