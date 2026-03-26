package com.novalabs.travelservice.application.dto;

public record CreateTripCommand(
        double originLat,
        double originLon,
        double destLat,
        double destLon,
        String transportMode
) {
}
