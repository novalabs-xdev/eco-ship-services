package com.novalabs.travelservice.infrastructure.adapters.in.rest.dto;

public record TripResponse(
        String id,
        double originLat,
        double originLon,
        double destLat,
        double destLon,
        String transportMode,
        double carbonKg
) {
}
