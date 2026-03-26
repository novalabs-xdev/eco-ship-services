package com.novalabs.shippingservice.application.services;

import com.novalabs.shippingservice.application.port.in.DeletePackageUseCase;
import com.novalabs.shippingservice.domain.exceptions.PackageNotFoundException;
import com.novalabs.shippingservice.domain.port.out.PackageRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PackageDeletionService implements DeletePackageUseCase {

    private final PackageRepositoryPort repositoryPort;


    @Override
    public void execute(Long id) {
// Vérification métier via le port de sortie
        if (!repositoryPort.existsById(id)) {
            throw new PackageNotFoundException(id);
        }

        // Logique de suppression
        repositoryPort.deleteById(id);

    }
}
