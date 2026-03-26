package com.novalabs.shippingservice.infrastructure.adapters.input.rest.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.novalabs.shippingservice.application.port.in.CreatePackageUseCase;
import com.novalabs.shippingservice.application.port.in.DeletePackageUseCase;
import com.novalabs.shippingservice.application.port.in.FindAllPackagesUseCase;
import com.novalabs.shippingservice.application.port.in.FindPackageByIdUseCase;
import com.novalabs.shippingservice.application.port.in.PatchPackageStatusUseCase;
import com.novalabs.shippingservice.application.port.in.UpdatePackageUseCase;
import com.novalabs.shippingservice.application.port.in.command.CreatePackageCommand;
import com.novalabs.shippingservice.application.port.in.command.PatchPackageStatusCommand;
import com.novalabs.shippingservice.domain.exceptions.DomainValidationException;
import com.novalabs.shippingservice.domain.model.PackageStatus;
import com.novalabs.shippingservice.domain.model.ShippingPackage;
import com.novalabs.shippingservice.domain.model.valueobjects.Address;
import com.novalabs.shippingservice.domain.model.valueobjects.Weight;
import com.novalabs.shippingservice.infrastructure.adapters.input.rest.advice.GlobalExceptionHandler;
import com.novalabs.shippingservice.infrastructure.adapters.input.rest.advice.GlobalResponseHandler;
import com.novalabs.shippingservice.infrastructure.adapters.input.rest.mapper.PackageRestMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PackageController.class)
@Import({PackageRestMapper.class, GlobalResponseHandler.class, GlobalExceptionHandler.class})
@ActiveProfiles("test")
class PackageControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CreatePackageUseCase createPackageUseCase;

    @MockitoBean
    private FindAllPackagesUseCase findAllPackagesUseCase;

    @MockitoBean
    private FindPackageByIdUseCase findPackageByIdUseCase;

    @MockitoBean
    private DeletePackageUseCase deletePackageUseCase;

    @MockitoBean
    private UpdatePackageUseCase updatePackageUseCase;

    @MockitoBean
    private PatchPackageStatusUseCase patchPackageStatusUseCase;

    @Test
    @DisplayName("Should wrap create response with HTTP 201")
    void shouldWrapCreateResponseWithHttp201() throws Exception {
        when(createPackageUseCase.execute(any(CreatePackageCommand.class))).thenReturn(samplePackage());
        when(findAllPackagesUseCase.execute(any(Pageable.class))).thenReturn(new PageImpl<>(List.of()));

        mockMvc.perform(post("/api/v1/packages")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(validPackageRequest())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value(201))
                .andExpect(jsonPath("$.data.id").value(1L))
                .andExpect(jsonPath("$.data.status").value("PENDING"));
    }

    @Test
    @DisplayName("Should return 204 without response body on delete")
    void shouldReturnNoContentOnDelete() throws Exception {
        doNothing().when(deletePackageUseCase).execute(1L);

        mockMvc.perform(delete("/api/v1/packages/1"))
                .andExpect(status().isNoContent())
                .andExpect(content().string(""));
    }

    @Test
    @DisplayName("Should return 400 when patch status is invalid")
    void shouldReturnBadRequestWhenPatchStatusIsInvalid() throws Exception {
        doThrow(new DomainValidationException("Le statut 'foo' est invalide"))
                .when(patchPackageStatusUseCase)
                .execute(ArgumentMatchers.eq(1L), any(PatchPackageStatusCommand.class));

        mockMvc.perform(patch("/api/v1/packages/1/status")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new StatusRequest("foo"))))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.errorCode").value("DOMAIN_VALIDATION_ERROR"));
    }

    private ShippingPackage samplePackage() {
        return ShippingPackage.builder()
                .id(1L)
                .description("Eco package")
                .weight(new Weight(10.5, "kg"))
                .origin(new Address("123 Green St", "Paris", "75000", "France"))
                .destination(new Address("456 Blue St", "Lyon", "69000", "France"))
                .status(PackageStatus.PENDING)
                .build();
    }

    private PackageRequestBody validPackageRequest() {
        return new PackageRequestBody(
                "Eco package",
                new WeightRequestBody(10.5, "kg"),
                new AddressRequestBody("123 Green St", "Paris", "75000", "France"),
                new AddressRequestBody("456 Blue St", "Lyon", "69000", "France")
        );
    }

    private record PackageRequestBody(
            String description,
            WeightRequestBody weight,
            AddressRequestBody origin,
            AddressRequestBody destination
    ) {
    }

    private record WeightRequestBody(double value, String unit) {
    }

    private record AddressRequestBody(String street, String city, String zipCode, String country) {
    }

    private record StatusRequest(String status) {
    }
}
