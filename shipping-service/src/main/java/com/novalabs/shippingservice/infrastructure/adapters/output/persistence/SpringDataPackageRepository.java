package com.novalabs.shippingservice.infrastructure.adapters.output.persistence;

import com.novalabs.shippingservice.infrastructure.adapters.output.entities.PackageEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataPackageRepository  extends JpaRepository<PackageEntity, Long> {
}
