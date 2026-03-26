package com.novalabs.shippingservice.infrastructure.adapters.input.rest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record WeightDto(
        @Positive(message = "Le poids doit être strictement positif")
        double value,
        @NotBlank(message = "L'unité est obligatoire")
        String unit
) {
}
