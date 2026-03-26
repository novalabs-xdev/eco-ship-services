package com.novalabs.shippingservice.application.port.in.command;

public record UpdatePackageCommand(
        String description,
        WeightCommand weight,
        AddressCommand origin,
        AddressCommand destination
) {
}
