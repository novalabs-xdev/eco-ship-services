package com.novalabs.shippingservice.application.port.in.command;

public record AddressCommand(
        String street,
        String city,
        String zipCode,
        String country
) {
}
