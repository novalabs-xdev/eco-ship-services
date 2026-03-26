package com.novalabs.shippingservice.application.port.in;

import com.novalabs.shippingservice.domain.model.ShippingPackage;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface FindAllPackagesUseCase {
    Page<ShippingPackage> execute(Pageable pageable);
}
