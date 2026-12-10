package com.krasimirkolchev.apicommon.dto;

import com.krasimirkolchev.apicommon.enums.RateStatus;

import java.math.BigDecimal;
import java.time.Instant;

public record ConversionResponse(
        String fromCurrency,
        String toCurrency,
        BigDecimal inputAmount,
        BigDecimal outputRate,
        BigDecimal outputAmount,
        RateStatus rateStatus,
        Instant timestamp,
        String provider) {
}
