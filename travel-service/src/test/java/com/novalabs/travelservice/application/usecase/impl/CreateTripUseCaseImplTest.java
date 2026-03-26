package com.novalabs.travelservice.application.usecase.impl;

import com.novalabs.travelservice.application.dto.CreateTripCommand;
import com.novalabs.travelservice.domain.factory.TripFactory;
import com.novalabs.travelservice.domain.model.TransportMode;
import com.novalabs.travelservice.domain.model.Trip;
import com.novalabs.travelservice.domain.ports.out.TripRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateTripUseCaseImplTest {

    @Mock
    private TripRepository tripRepository;

    @Mock
    private TripFactory tripFactory;

    @InjectMocks
    private CreateTripUseCaseImpl createTripUseCase;

    @Test
    @DisplayName("Should create and persist a trip")
    void shouldCreateAndPersistTrip() {
        CreateTripCommand command = new CreateTripCommand(48.8566, 2.3522, 45.7640, 4.8357, "TRAIN");
        Trip trip = new TripFactory().create(
                new com.novalabs.travelservice.domain.model.valueobjects.Coordinates(48.8566, 2.3522),
                new com.novalabs.travelservice.domain.model.valueobjects.Coordinates(45.7640, 4.8357),
                TransportMode.TRAIN
        );

        when(tripFactory.create(any(), any(), any())).thenReturn(trip);
        when(tripRepository.save(trip)).thenReturn(trip);

        Trip result = createTripUseCase.execute(command);

        assertNotNull(result);
        assertEquals(TransportMode.TRAIN, result.mode());
        verify(tripFactory).create(any(), any(), any());
        verify(tripRepository).save(trip);
    }
}
