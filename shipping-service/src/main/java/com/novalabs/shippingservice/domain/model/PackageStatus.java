package com.novalabs.shippingservice.domain.model;

import com.novalabs.shippingservice.domain.exceptions.DomainValidationException;

public enum PackageStatus {
    PENDING, ASSIGNED, DELIVERED;

    public static PackageStatus from(String value) {
        if (value == null || value.isBlank()) {
            throw new DomainValidationException("Le statut est obligatoire");
        }

        try {
            return PackageStatus.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new DomainValidationException("Le statut '" + value + "' est invalide");
        }
    }
}
