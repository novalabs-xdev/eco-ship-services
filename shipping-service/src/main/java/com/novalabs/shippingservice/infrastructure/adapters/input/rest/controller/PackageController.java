package com.novalabs.shippingservice.infrastructure.adapters.input.rest.controller;

import com.novalabs.shippingservice.application.port.in.*;
import com.novalabs.shippingservice.infrastructure.adapters.input.rest.api.PackageApi;
import com.novalabs.shippingservice.infrastructure.adapters.input.rest.dto.PatchPackageStatusRequest;
import com.novalabs.shippingservice.infrastructure.adapters.input.rest.dto.PackageRequest;
import com.novalabs.shippingservice.infrastructure.adapters.input.rest.dto.PackageResponse;
import com.novalabs.shippingservice.infrastructure.adapters.input.rest.mapper.PackageRestMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/packages")
@RequiredArgsConstructor
public class PackageController implements PackageApi {

    private final CreatePackageUseCase createPackageUseCase;
    private final FindAllPackagesUseCase findAllUseCase;
    private final FindPackageByIdUseCase findByIdUseCase;
    private final DeletePackageUseCase deleteUseCase;
    private final PackageRestMapper packageRestMapper;
    private final UpdatePackageUseCase updatePackageUseCase;
    private final PatchPackageStatusUseCase patchPackageStatusUseCase;

    @Override
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PackageResponse create(@Valid @RequestBody PackageRequest request) {
        return packageRestMapper.toResponse(
                createPackageUseCase.execute(packageRestMapper.toCreateCommand(request))
        );
    }

    @Override
    @GetMapping
    public Page<PackageResponse> findAll(Pageable pageable) {
        // On mappe chaque élément de la Page de Domaine vers DTO
        return findAllUseCase.execute(pageable)
                .map(packageRestMapper::toResponse);
    }

    @Override
    @GetMapping("/{id}")
    public PackageResponse findById(@PathVariable Long id) {
        var domain = findByIdUseCase.execute(id);
        return packageRestMapper.toResponse(domain);
    }

    @Override
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        deleteUseCase.execute(id);
    }

    @Override
    @PutMapping("/{id}")
    public PackageResponse update(@PathVariable Long id, @Valid @RequestBody PackageRequest request) {
        return packageRestMapper.toResponse(
                updatePackageUseCase.execute(id, packageRestMapper.toUpdateCommand(request))
        );
    }

    @Override
    @PatchMapping("/{id}/status")
    public PackageResponse patchStatus(@PathVariable Long id, @Valid @RequestBody PatchPackageStatusRequest request) {
        return packageRestMapper.toResponse(
                patchPackageStatusUseCase.execute(id, packageRestMapper.toPatchStatusCommand(request))
        );
    }
}
