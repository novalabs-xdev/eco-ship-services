package com.novalabs.travelservice.domain.model;

import com.novalabs.travelservice.domain.exceptions.DomainValidationException;

public enum TransportMode {
    BIKE,
    TRAIN,
    ELECTRIC_VEHICLE;

    public static TransportMode from(String value) {
        if (value == null || value.isBlank()) {
            throw new DomainValidationException("Le mode de transport est obligatoire");
        }

        try {
            return TransportMode.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new DomainValidationException("Le mode de transport '" + value + "' est invalide");
        }
    }
}
