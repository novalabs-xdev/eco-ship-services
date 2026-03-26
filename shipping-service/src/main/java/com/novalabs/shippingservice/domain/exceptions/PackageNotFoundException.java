package com.novalabs.shippingservice.domain.exceptions;

public class PackageNotFoundException extends DomainValidationException {
    public PackageNotFoundException(String message) {
        super(message);
    }

    public PackageNotFoundException(Long id) {
        super("Le colis avec l'ID " + id + " n'existe pas dans notre système.");
    }
}
