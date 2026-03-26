package com.novalabs.shippingservice.application.port.in;

import com.novalabs.shippingservice.application.port.in.command.PatchPackageStatusCommand;
import com.novalabs.shippingservice.domain.model.ShippingPackage;

public interface PatchPackageStatusUseCase {
    ShippingPackage execute(Long id, PatchPackageStatusCommand command);
}
