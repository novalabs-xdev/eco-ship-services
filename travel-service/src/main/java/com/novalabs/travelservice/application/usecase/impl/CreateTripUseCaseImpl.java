package com.novalabs.travelservice.application.usecase.impl;

import com.novalabs.travelservice.application.dto.CreateTripCommand;
import com.novalabs.travelservice.application.usecase.CreateTripUseCase;
import com.novalabs.travelservice.domain.factory.TripFactory;
import com.novalabs.travelservice.domain.model.TransportMode;
import com.novalabs.travelservice.domain.model.Trip;
import com.novalabs.travelservice.domain.model.valueobjects.Coordinates;
import com.novalabs.travelservice.domain.ports.out.TripRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateTripUseCaseImpl implements CreateTripUseCase {

    private final TripRepository tripRepository;
    private final TripFactory tripFactory;

    @Override
    public Trip execute(CreateTripCommand command) {
        Trip trip = tripFactory.create(
                new Coordinates(command.originLat(), command.originLon()),
                new Coordinates(command.destLat(), command.destLon()),
                TransportMode.from(command.transportMode())
        );
        return tripRepository.save(trip);
    }
}
