package com.novalabs.travelservice.infrastructure.adapters.in.rest.controller;


import com.novalabs.travelservice.application.usecase.CreateTripUseCase;
import com.novalabs.travelservice.infrastructure.adapters.in.rest.dto.CreateTripRequest;
import com.novalabs.travelservice.infrastructure.adapters.in.rest.dto.TripResponse;
import com.novalabs.travelservice.infrastructure.adapters.in.rest.mapper.TripRestMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/trips")
@RequiredArgsConstructor
public class TripController {
    private final CreateTripUseCase useCase;
    private final TripRestMapper tripRestMapper;


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TripResponse create(@Valid @RequestBody CreateTripRequest command) {
        return tripRestMapper.toResponse(
                useCase.execute(tripRestMapper.toCreateCommand(command))
        );
    }

}
