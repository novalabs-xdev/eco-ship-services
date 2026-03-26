package com.novalabs.travelservice.domain.model.valueobjects;

import com.novalabs.travelservice.domain.exceptions.DomainValidationException;

public record Coordinates(double latitude, double longitude) {
    public Coordinates {
        if (latitude < -90 || latitude > 90) {
            throw new DomainValidationException("Latitude invalide");
        }
        if (longitude < -180 || longitude > 180) {
            throw new DomainValidationException("Longitude invalide");
        }
    }
}
