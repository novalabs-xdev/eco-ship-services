package com.novalabs.shippingservice.infrastructure.adapters.input.rest.dto;

import jakarta.validation.constraints.NotBlank;

public record PatchPackageStatusRequest(
        @NotBlank(message = "Le statut est obligatoire")
        String status
) {
}
