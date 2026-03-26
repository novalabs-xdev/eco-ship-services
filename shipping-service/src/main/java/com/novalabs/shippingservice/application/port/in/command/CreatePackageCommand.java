package com.novalabs.shippingservice.application.port.in.command;

public record CreatePackageCommand(
        String description,
        WeightCommand weight,
        AddressCommand origin,
        AddressCommand destination
) {
}
