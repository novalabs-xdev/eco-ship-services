package com.novalabs.shippingservice.application.port.in;

import com.novalabs.shippingservice.application.port.in.command.CreatePackageCommand;
import com.novalabs.shippingservice.domain.model.ShippingPackage;

public interface CreatePackageUseCase {
    ShippingPackage execute(CreatePackageCommand command);
}
