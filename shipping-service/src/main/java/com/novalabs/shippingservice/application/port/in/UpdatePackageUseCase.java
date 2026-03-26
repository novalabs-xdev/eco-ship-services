package com.novalabs.shippingservice.application.port.in;

import com.novalabs.shippingservice.application.port.in.command.UpdatePackageCommand;
import com.novalabs.shippingservice.domain.model.ShippingPackage;

public interface UpdatePackageUseCase {
    ShippingPackage execute(Long id, UpdatePackageCommand command);
}
