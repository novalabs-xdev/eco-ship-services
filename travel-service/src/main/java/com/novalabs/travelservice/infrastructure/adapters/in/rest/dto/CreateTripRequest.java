package com.novalabs.travelservice.infrastructure.adapters.in.rest.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record CreateTripRequest(
        @Min(value = -90, message = "Latitude origine invalide")
        @Max(value = 90, message = "Latitude origine invalide")
        double originLat,
        @Min(value = -180, message = "Longitude origine invalide")
        @Max(value = 180, message = "Longitude origine invalide")
        double originLon,
        @Min(value = -90, message = "Latitude destination invalide")
        @Max(value = 90, message = "Latitude destination invalide")
        double destLat,
        @Min(value = -180, message = "Longitude destination invalide")
        @Max(value = 180, message = "Longitude destination invalide")
        double destLon,
        @NotBlank(message = "Le mode de transport est obligatoire")
        String transportMode
) {
}
