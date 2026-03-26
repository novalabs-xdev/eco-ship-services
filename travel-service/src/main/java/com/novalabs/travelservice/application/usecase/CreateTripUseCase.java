package com.novalabs.travelservice.application.usecase;

import com.novalabs.travelservice.application.dto.CreateTripCommand;
import com.novalabs.travelservice.domain.model.Trip;

public interface CreateTripUseCase {
    Trip execute(CreateTripCommand command);
}
