package com.novalabs.shippingservice.domain.model.valueobjects;

import com.novalabs.shippingservice.domain.exceptions.DomainValidationException;
import lombok.Builder;

@Builder
public record Weight(double value, String unit) {
    public Weight {
        if (value <= 0) {
            throw new DomainValidationException("Le poids doit être strictement positif");
        }
        if (unit == null || unit.isBlank()) {
            throw new DomainValidationException("L'unité est obligatoire (kg, g, etc.)");
        }
    }
}