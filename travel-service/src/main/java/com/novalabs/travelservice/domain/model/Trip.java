package com.novalabs.travelservice.domain.model;

import com.novalabs.travelservice.domain.exceptions.DomainValidationException;
import com.novalabs.travelservice.domain.model.valueobjects.CarbonFootprint;
import com.novalabs.travelservice.domain.model.valueobjects.Route;
import lombok.EqualsAndHashCode;

public record Trip(@EqualsAndHashCode.Include String id, Route route, TransportMode mode, CarbonFootprint carbon) {
    public Trip {
        validate(id, route, mode, carbon);

    }

    private void validate(
            String id,
            Route route,
            TransportMode mode,
            CarbonFootprint carbon
    ) {
        if (id == null || id.isBlank()) {
            throw new DomainValidationException("Trip id invalide");
        }

        if (route == null) {
            throw new DomainValidationException("Route obligatoire");
        }

        if (mode == null) {
            throw new DomainValidationException("Mode de transport obligatoire");
        }

        if (carbon == null) {
            throw new DomainValidationException("Empreinte carbone obligatoire");
        }
    }

}
