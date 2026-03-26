package com.novalabs.travelservice.infrastructure.adapters.in.rest.mapper;

import com.novalabs.travelservice.application.dto.CreateTripCommand;
import com.novalabs.travelservice.domain.model.Trip;
import com.novalabs.travelservice.infrastructure.adapters.in.rest.dto.CreateTripRequest;
import com.novalabs.travelservice.infrastructure.adapters.in.rest.dto.TripResponse;
import org.springframework.stereotype.Component;

@Component
public class TripRestMapper {

    public CreateTripCommand toCreateCommand(CreateTripRequest request) {
        return new CreateTripCommand(
                request.originLat(),
                request.originLon(),
                request.destLat(),
                request.destLon(),
                request.transportMode()
        );
    }

    public TripResponse toResponse(Trip trip) {
        return new TripResponse(
                trip.id(),
                trip.route().origin().latitude(),
                trip.route().origin().longitude(),
                trip.route().destination().latitude(),
                trip.route().destination().longitude(),
                trip.mode().name(),
                trip.carbon().valueKg()
        );
    }
}
