package com.novalabs.shippingservice.application.services;

import com.novalabs.shippingservice.application.port.in.FindAllPackagesUseCase;
import com.novalabs.shippingservice.application.port.in.FindPackageByIdUseCase;
import com.novalabs.shippingservice.domain.exceptions.PackageNotFoundException;
import com.novalabs.shippingservice.domain.model.ShippingPackage;
import com.novalabs.shippingservice.domain.port.out.PackageRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PackageFinderService implements FindAllPackagesUseCase, FindPackageByIdUseCase {

    private final PackageRepositoryPort repositoryPort;


    @Override
    public Page<ShippingPackage> execute(Pageable pageable) {
        // Simple délégation au port de sortie (ton adaptateur JPA)
        return repositoryPort.findAll(pageable);
    }

    @Override
    public ShippingPackage execute(Long id) {
        // Utilisation de ton exception personnalisée ici !
        return repositoryPort.findById(id)
                .orElseThrow(() -> new PackageNotFoundException(id));
    }
}
