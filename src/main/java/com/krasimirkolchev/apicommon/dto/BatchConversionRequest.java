package com.krasimirkolchev.apicommon.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record BatchConversionRequest(
        @NotEmpty(message = "ConversionRequests must not be empty")
        List<@Valid ConversionRequest> conversionRequests
) {
}
