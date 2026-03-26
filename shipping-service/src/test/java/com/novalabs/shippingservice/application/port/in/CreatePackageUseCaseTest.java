package com.novalabs.shippingservice.application.port.in;

import com.novalabs.shippingservice.application.port.in.command.AddressCommand;
import com.novalabs.shippingservice.application.port.in.command.CreatePackageCommand;
import com.novalabs.shippingservice.application.port.in.command.WeightCommand;
import com.novalabs.shippingservice.application.services.CreatePackageService;
import com.novalabs.shippingservice.domain.exceptions.DomainValidationException;
import com.novalabs.shippingservice.domain.model.PackageStatus;
import com.novalabs.shippingservice.domain.model.ShippingPackage;
import com.novalabs.shippingservice.domain.model.valueobjects.Address;
import com.novalabs.shippingservice.domain.model.valueobjects.Weight;
import com.novalabs.shippingservice.domain.port.out.PackageRepositoryPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class CreatePackageUseCaseTest {

    @Mock
    private PackageRepositoryPort packageOutputPort; // Notre interface Repository (Port)

    @InjectMocks
    private CreatePackageService createPackageService; // L'implémentation du UseCase

    @Test
    @DisplayName("Should save package when weight and address are valid")
    void shouldSavePackageWhenValid() {
        // GIVEN
        var command = new CreatePackageCommand(
                "description",
                new WeightCommand(10.5, "kg"),
                new AddressCommand("123 Rue de l'Éco", "Paris", "75000", "France"),
                new AddressCommand("123 Rue de l'Éco", "Paris", "75000", "France")
        );
        var domainPackage = ShippingPackage.builder()
                .origin(new Address("123 Rue de l'Éco", "Paris", "75000", "France"))
                .weight(new Weight(10.5, "kg"))
                .description("description")
                .destination(new Address("123 Rue de l'Éco", "Paris", "75000", "France"))
                .status(PackageStatus.PENDING)
                .id(null)
                .build();

        when(packageOutputPort.save(any(ShippingPackage.class))).thenReturn(domainPackage);

        // WHEN
        var result = createPackageService.execute(command);

        // THEN
        assertNotNull(result);
        assertEquals(PackageStatus.PENDING, result.getStatus());
        verify(packageOutputPort, times(1)).save(any(ShippingPackage.class));
    }

    @Test
    @DisplayName("Should throw exception when weight is negative")
    void shouldThrowExceptionWhenWeightIsNegative() {
        // Le test s'arrête ici car le Value Object s'auto-protège
        assertThrows(DomainValidationException.class, () -> {
            new Weight(-1.0, "kg");
        });
    }

}
