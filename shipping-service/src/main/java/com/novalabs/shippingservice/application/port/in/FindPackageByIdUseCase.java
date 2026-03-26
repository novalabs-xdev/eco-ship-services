package com.novalabs.shippingservice.application.port.in;

import com.novalabs.shippingservice.domain.model.ShippingPackage;

public interface FindPackageByIdUseCase {
    ShippingPackage execute(Long id);
}
