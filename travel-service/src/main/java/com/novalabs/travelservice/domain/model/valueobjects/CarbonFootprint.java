package com.novalabs.travelservice.domain.model.valueobjects;

import com.novalabs.travelservice.domain.exceptions.DomainValidationException;

public record CarbonFootprint(
        double valueKg
) {
    public CarbonFootprint {
        if (valueKg < 0) {
            throw new DomainValidationException("Empreinte carbone invalide");
        }
    }
}
