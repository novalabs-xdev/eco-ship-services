package com.novalabs.travelservice.domain.exceptions;

public class TripNotFoundException extends DomainValidationException {
    public TripNotFoundException(String message) {
        super(message);
    }
}
