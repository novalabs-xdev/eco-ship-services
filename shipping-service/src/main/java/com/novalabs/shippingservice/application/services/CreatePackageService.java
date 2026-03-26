package com.novalabs.shippingservice.application.services;


import com.novalabs.shippingservice.application.port.in.CreatePackageUseCase;
import com.novalabs.shippingservice.application.port.in.command.AddressCommand;
import com.novalabs.shippingservice.application.port.in.command.CreatePackageCommand;
import com.novalabs.shippingservice.application.port.in.command.WeightCommand;
import com.novalabs.shippingservice.domain.model.PackageStatus;
import com.novalabs.shippingservice.domain.model.ShippingPackage;
import com.novalabs.shippingservice.domain.model.valueobjects.Address;
import com.novalabs.shippingservice.domain.model.valueobjects.Weight;
import com.novalabs.shippingservice.domain.port.out.PackageRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreatePackageService implements CreatePackageUseCase {

    private final PackageRepositoryPort repositoryPort;

    @Override
    public ShippingPackage execute(CreatePackageCommand command) {
        ShippingPackage shippingPackage = ShippingPackage.builder()
                .description(command.description())
                .weight(toWeight(command.weight()))
                .origin(toAddress(command.origin()))
                .destination(toAddress(command.destination()))
                .build();

        // Logique métier : Initialisation obligatoire
        shippingPackage.setStatus(PackageStatus.PENDING);

        // Sauvegarde via le port de sortie (Infrastructure)
        return repositoryPort.save(shippingPackage);
    }

    private Address toAddress(AddressCommand command) {
        return new Address(command.street(), command.city(), command.zipCode(), command.country());
    }

    private Weight toWeight(WeightCommand command) {
        return new Weight(command.value(), command.unit());
    }
}
