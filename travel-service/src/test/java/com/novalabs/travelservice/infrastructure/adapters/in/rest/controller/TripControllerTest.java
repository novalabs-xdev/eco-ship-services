package com.novalabs.travelservice.infrastructure.adapters.in.rest.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.novalabs.travelservice.application.dto.CreateTripCommand;
import com.novalabs.travelservice.application.usecase.CreateTripUseCase;
import com.novalabs.travelservice.domain.exceptions.DomainValidationException;
import com.novalabs.travelservice.domain.factory.TripFactory;
import com.novalabs.travelservice.domain.model.Trip;
import com.novalabs.travelservice.infrastructure.adapters.in.rest.advice.GlobalExceptionHandler;
import com.novalabs.travelservice.infrastructure.adapters.in.rest.advice.GlobalResponseHandler;
import com.novalabs.travelservice.infrastructure.adapters.in.rest.mapper.TripRestMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TripController.class)
@Import({TripRestMapper.class, GlobalResponseHandler.class, GlobalExceptionHandler.class})
@ActiveProfiles("test")
class TripControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CreateTripUseCase createTripUseCase;

    @Test
    @DisplayName("Should create trip with HTTP 201")
    void shouldCreateTripWithHttp201() throws Exception {
        Trip trip = new TripFactory().create(
                new com.novalabs.travelservice.domain.model.valueobjects.Coordinates(48.8566, 2.3522),
                new com.novalabs.travelservice.domain.model.valueobjects.Coordinates(45.7640, 4.8357),
                com.novalabs.travelservice.domain.model.TransportMode.TRAIN
        );

        when(createTripUseCase.execute(any(CreateTripCommand.class))).thenReturn(trip);

        mockMvc.perform(post("/api/v1/trips")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(
                                new CreateTripRequestBody(48.8566, 2.3522, 45.7640, 4.8357, "TRAIN")
                        )))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value(201))
                .andExpect(jsonPath("$.data.transportMode").value("TRAIN"));
    }

    @Test
    @DisplayName("Should return 400 when transport mode is invalid")
    void shouldReturn400WhenTransportModeIsInvalid() throws Exception {
        doThrow(new DomainValidationException("Le mode de transport 'PLANE' est invalide"))
                .when(createTripUseCase)
                .execute(any(CreateTripCommand.class));

        mockMvc.perform(post("/api/v1/trips")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(
                                new CreateTripRequestBody(48.8566, 2.3522, 45.7640, 4.8357, "PLANE")
                        )))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("DOMAIN_VALIDATION_ERROR"));
    }

    private record CreateTripRequestBody(
            double originLat,
            double originLon,
            double destLat,
            double destLon,
            String transportMode
    ) {
    }
}
