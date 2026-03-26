package com.novalabs.travelservice.domain.factory;

import com.novalabs.travelservice.domain.exceptions.DomainValidationException;
import com.novalabs.travelservice.domain.model.TransportMode;
import com.novalabs.travelservice.domain.model.Trip;
import com.novalabs.travelservice.domain.model.strategy.*;
import com.novalabs.travelservice.domain.model.valueobjects.CarbonFootprint;
import com.novalabs.travelservice.domain.model.valueobjects.Coordinates;
import com.novalabs.travelservice.domain.model.valueobjects.Route;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class TripFactory {

    public Trip create(
            Coordinates origin,
            Coordinates destination,
            TransportMode mode
    ) {

        validate(origin, destination, mode);

        // 1. Construire la route
        Route route = new Route(origin, destination);

        // 2. Résoudre la stratégie
        CarbonStrategy strategy = resolveStrategy(mode);

        // 3. Calcul carbone
        double carbonValue = strategy.calculate(route.distanceKm());

        // 4. Value Object carbone
        CarbonFootprint carbon = new CarbonFootprint(carbonValue);

        // 5. Création du Trip (Aggregate pur)
        return new Trip(
                UUID.randomUUID().toString(),
                route,
                mode,
                carbon
        );
    }

    private void validate(
            Coordinates origin,
            Coordinates destination,
            TransportMode mode
    ) {
        if (origin == null || destination == null) {
            throw new DomainValidationException("Les coordonnées sont obligatoires");
        }

        if (mode == null) {
            throw new DomainValidationException("Le mode de transport est obligatoire");
        }

        if (origin.equals(destination)) {
            throw new DomainValidationException("Origine et destination identiques");
        }
    }

    private CarbonStrategy resolveStrategy(TransportMode mode) {
        return switch (mode) {
            case BIKE -> new BikeStrategy();
            case TRAIN -> new TrainStrategy();
            case ELECTRIC_VEHICLE -> new ElectricVehicleStrategy();
        };
    }
}
