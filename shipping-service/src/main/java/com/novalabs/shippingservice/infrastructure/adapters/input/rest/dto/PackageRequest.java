package com.novalabs.shippingservice.infrastructure.adapters.input.rest.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PackageRequest(
        @NotBlank(message = "La description est obligatoire")
        String description,
        @Valid
        @NotNull(message = "Le poids est obligatoire")
        WeightDto weight,
        @Valid
        @NotNull(message = "L'adresse d'origine est obligatoire")
        AddressDto origin,
        @Valid
        @NotNull(message = "L'adresse de destination est obligatoire")
        AddressDto destination
) {
}
