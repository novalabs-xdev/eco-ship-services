package com.novalabs.travelservice.domain.model.valueobjects;

import com.novalabs.travelservice.domain.exceptions.DomainValidationException;

public record Route(
        Coordinates origin, Coordinates destination
) {

    private static final double EARTH_RADIUS_KM = 6371.0;

    public Route {
        if (origin == null || destination == null) {
            throw new DomainValidationException("Route invalide");
        }
    }

    public double distanceKm() {
        double lat1 = Math.toRadians(origin.latitude());
        double lon1 = Math.toRadians(origin.longitude());
        double lat2 = Math.toRadians(destination.latitude());
        double lon2 = Math.toRadians(destination.longitude());

        double dLat = lat2 - lat1;
        double dLon = lon2 - lon1;

        double a = Math.pow(Math.sin(dLat / 2), 2)
                + Math.cos(lat1) * Math.cos(lat2)
                * Math.pow(Math.sin(dLon / 2), 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return EARTH_RADIUS_KM * c;
    }
}
