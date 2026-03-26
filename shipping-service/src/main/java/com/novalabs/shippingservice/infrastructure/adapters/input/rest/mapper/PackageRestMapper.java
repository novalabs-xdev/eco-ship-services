package com.novalabs.shippingservice.infrastructure.adapters.input.rest.mapper;

import com.novalabs.shippingservice.application.port.in.command.AddressCommand;
import com.novalabs.shippingservice.application.port.in.command.CreatePackageCommand;
import com.novalabs.shippingservice.application.port.in.command.PatchPackageStatusCommand;
import com.novalabs.shippingservice.application.port.in.command.UpdatePackageCommand;
import com.novalabs.shippingservice.application.port.in.command.WeightCommand;
import com.novalabs.shippingservice.domain.model.ShippingPackage;
import com.novalabs.shippingservice.infrastructure.adapters.input.rest.dto.AddressDto;
import com.novalabs.shippingservice.infrastructure.adapters.input.rest.dto.PatchPackageStatusRequest;
import com.novalabs.shippingservice.infrastructure.adapters.input.rest.dto.PackageRequest;
import com.novalabs.shippingservice.infrastructure.adapters.input.rest.dto.PackageResponse;
import com.novalabs.shippingservice.infrastructure.adapters.input.rest.dto.WeightDto;
import org.springframework.stereotype.Component;

@Component
public class PackageRestMapper {
    public CreatePackageCommand toCreateCommand(PackageRequest request) {
        return new CreatePackageCommand(
                request.description(),
                toWeightCommand(request.weight()),
                toAddressCommand(request.origin()),
                toAddressCommand(request.destination())
        );
    }

    public UpdatePackageCommand toUpdateCommand(PackageRequest request) {
        return new UpdatePackageCommand(
                request.description(),
                toWeightCommand(request.weight()),
                toAddressCommand(request.origin()),
                toAddressCommand(request.destination())
        );
    }

    public PatchPackageStatusCommand toPatchStatusCommand(PatchPackageStatusRequest request) {
        return new PatchPackageStatusCommand(request.status());
    }

    public PackageResponse toResponse(ShippingPackage domain) {
        return new PackageResponse(
                domain.getId(),
                domain.getDescription(),
                new WeightDto(domain.getWeight().value(), domain.getWeight().unit()),
                new AddressDto(
                        domain.getOrigin().street(),
                        domain.getOrigin().city(),
                        domain.getOrigin().zipCode(),
                        domain.getOrigin().country()
                ),
                new AddressDto(
                        domain.getDestination().street(),
                        domain.getDestination().city(),
                        domain.getDestination().zipCode(),
                        domain.getDestination().country()
                ),
                domain.getStatus().name()
        );
    }

    private AddressCommand toAddressCommand(AddressDto dto) {
        return new AddressCommand(dto.street(), dto.city(), dto.zipCode(), dto.country());
    }

    private WeightCommand toWeightCommand(WeightDto dto) {
        return new WeightCommand(dto.value(), dto.unit());
    }
}
