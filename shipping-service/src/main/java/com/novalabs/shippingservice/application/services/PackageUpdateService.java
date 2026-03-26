package com.novalabs.shippingservice.application.services;


import com.novalabs.shippingservice.application.port.in.PatchPackageStatusUseCase;
import com.novalabs.shippingservice.application.port.in.UpdatePackageUseCase;
import com.novalabs.shippingservice.application.port.in.command.AddressCommand;
import com.novalabs.shippingservice.application.port.in.command.PatchPackageStatusCommand;
import com.novalabs.shippingservice.application.port.in.command.UpdatePackageCommand;
import com.novalabs.shippingservice.application.port.in.command.WeightCommand;
import com.novalabs.shippingservice.domain.exceptions.PackageNotFoundException;
import com.novalabs.shippingservice.domain.model.PackageStatus;
import com.novalabs.shippingservice.domain.model.ShippingPackage;
import com.novalabs.shippingservice.domain.model.valueobjects.Address;
import com.novalabs.shippingservice.domain.model.valueobjects.Weight;
import com.novalabs.shippingservice.domain.port.out.PackageRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PackageUpdateService implements UpdatePackageUseCase, PatchPackageStatusUseCase {

    private final PackageRepositoryPort repositoryPort;


    @Override
    @Transactional
    public ShippingPackage execute(Long id, UpdatePackageCommand command) {
        // 1. Vérifier l'existence
        if (!repositoryPort.existsById(id)) {
            throw new PackageNotFoundException(id);
        }

        ShippingPackage domainRequest = ShippingPackage.builder()
                .description(command.description())
                .weight(toWeight(command.weight()))
                .origin(toAddress(command.origin()))
                .destination(toAddress(command.destination()))
                .build();

        // 2. On s'assure que l'ID est bien celui de l'URL
        domainRequest.setId(id);
        domainRequest.setStatus(repositoryPort.findById(id)
                .orElseThrow(() -> new PackageNotFoundException(id))
                .getStatus());

        // 3. Sauvegarder (écrase l'ancien)
        return repositoryPort.save(domainRequest);
    }

    @Override
    public ShippingPackage execute(Long id, PatchPackageStatusCommand command) {
        ShippingPackage existing = repositoryPort.findById(id)
                .orElseThrow(() -> new PackageNotFoundException(id));

        // Logique métier : On ne change que le statut
        existing.setStatus(PackageStatus.from(command.status()));

        return repositoryPort.save(existing);
    }

    private Address toAddress(AddressCommand command) {
        return new Address(command.street(), command.city(), command.zipCode(), command.country());
    }

    private Weight toWeight(WeightCommand command) {
        return new Weight(command.value(), command.unit());
    }
}
