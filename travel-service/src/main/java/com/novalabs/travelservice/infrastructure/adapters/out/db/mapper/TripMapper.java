package com.novalabs.travelservice.infrastructure.adapters.out.db.mapper;

import com.novalabs.travelservice.domain.model.TransportMode;
import com.novalabs.travelservice.domain.model.Trip;
import com.novalabs.travelservice.domain.model.valueobjects.CarbonFootprint;
import com.novalabs.travelservice.domain.model.valueobjects.Coordinates;
import com.novalabs.travelservice.domain.model.valueobjects.Route;
import com.novalabs.travelservice.infrastructure.adapters.out.db.entities.TripEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TripMapper {

    // Transforme l'entité DB en objet métier
    public Trip toDomain(TripEntity entity) {
        if (entity == null) return null;

        return new Trip(
                entity.getId(),
                new Route(
                        new Coordinates(entity.getOriginLat(), entity.getOriginLon()),
                        new Coordinates(entity.getDestinationLat(), entity.getDestinationLon())
                ),
                TransportMode.from(entity.getTransportMode()),
                new CarbonFootprint(entity.getCarbonKg())
        );
    }

    // Transforme l'objet métier en entité DB

    public TripEntity toEntity(Trip domain) {
        if (domain == null) return null;
        return TripEntity.builder()
                .id(domain.id())
                .originLat(domain.route().origin().latitude())
                .originLon(domain.route().origin().longitude())
                .destinationLat(domain.route().destination().latitude())
                .destinationLon(domain.route().destination().longitude())
                .transportMode(domain.mode().name())
                .carbonKg(domain.carbon().valueKg())
                .build();
    }

    // Pour les listes
    public List<Trip> toDomainList(List<TripEntity> entities) {
        return entities == null ? null : entities.stream().map(this::toDomain).toList();
    }
}
