package com.novalabs.shippingservice.infrastructure.adapters.input.rest.dto;

public record PackageResponse(
        Long id,
        String description,
        WeightDto weight,
        AddressDto origin,
        AddressDto destination,
        String status
) {
}
