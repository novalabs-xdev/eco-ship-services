package com.novalabs.shippingservice.infrastructure.config;

import com.novalabs.shippingservice.application.port.in.CreatePackageUseCase;
import com.novalabs.shippingservice.application.services.CreatePackageService;
import com.novalabs.shippingservice.domain.port.out.PackageRepositoryPort;

//@Configuration
public class BeanConfiguration {

    //    @Bean
    public CreatePackageUseCase createPackageUseCase(PackageRepositoryPort repositoryPort) {
        return new CreatePackageService(repositoryPort);
    }
}
