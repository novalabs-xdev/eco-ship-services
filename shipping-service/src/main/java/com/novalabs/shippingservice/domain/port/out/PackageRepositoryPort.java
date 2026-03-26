package com.novalabs.shippingservice.domain.port.out;

import com.novalabs.shippingservice.domain.model.ShippingPackage;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface PackageRepositoryPort {
    ShippingPackage save(ShippingPackage shippingPackage);

    Optional<ShippingPackage> findById(Long id);

    List<ShippingPackage> findAll();

    Page<ShippingPackage> findAll(Pageable pageable);
    
    boolean existsById(Long id);

    void deleteById(Long id);
}
