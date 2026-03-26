package com.novalabs.shippingservice.application.port.in.command;

public record WeightCommand(
        double value,
        String unit
) {
}
