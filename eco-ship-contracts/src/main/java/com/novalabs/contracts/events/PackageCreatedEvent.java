package com.novalabs.contracts.events;

import java.time.Instant;

public record PackageCreatedEvent(
        String packageId,
        double originLat,
        double originLon,
        double destLat,
        double destLon,
        String suggestedTransportMode,
        Instant occurredAt
) {
}