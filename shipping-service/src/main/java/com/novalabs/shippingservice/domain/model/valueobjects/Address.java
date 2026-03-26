package com.novalabs.shippingservice.domain.model.valueobjects;

import com.novalabs.shippingservice.domain.exceptions.DomainValidationException;
import lombok.Builder;

@Builder
public record Address(String street, String city, String zipCode, String country) {
    public Address {
        if (isBlank(street)) {
            throw new DomainValidationException("La rue est obligatoire");
        }
        if (isBlank(city)) {
            throw new DomainValidationException("La ville est obligatoire");
        }
        if (isBlank(zipCode)) {
            throw new DomainValidationException("Le code postal est obligatoire");
        }
        if (isBlank(country)) {
            throw new DomainValidationException("Le pays est obligatoire");
        }
    }

    public String getFullAddress() {
        return street + ", " + zipCode + " " + city;
    }

    private static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
