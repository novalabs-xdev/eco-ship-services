package com.novalabs.travelservice.infrastructure.adapters.out.messaging.listeners;

import com.novalabs.contracts.events.PackageCreatedEvent;
import com.novalabs.travelservice.application.dto.CreateTripCommand;
import com.novalabs.travelservice.application.usecase.CreateTripUseCase;
import org.springframework.stereotype.Component;

@Component
public class PackageCreatedListener {
    private final CreateTripUseCase useCase;

    public PackageCreatedListener(CreateTripUseCase useCase) {
        this.useCase = useCase;
    }

    //    @KafkaListener(topics = "package-created")
    public void handle(PackageCreatedEvent event) {

        CreateTripCommand command = new CreateTripCommand(
                event.originLat(),
                event.originLon(),
                event.destLat(),
                event.destLon(),
                "TRAIN"
        );

        useCase.execute(command);
    }
}
