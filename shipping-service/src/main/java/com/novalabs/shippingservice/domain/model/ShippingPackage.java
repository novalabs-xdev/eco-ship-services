package com.novalabs.shippingservice.domain.model;

import com.novalabs.shippingservice.domain.model.valueobjects.Address;
import com.novalabs.shippingservice.domain.model.valueobjects.Weight;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ShippingPackage {
    private Long id;
    private String description;
    private Weight weight;
    private Address origin;
    private Address destination;
    private PackageStatus status; // Enum: PENDING, ASSIGNED, DELIVERED

    // Le métier devient simple
    public boolean isInternational() {
        return !origin.country().equalsIgnoreCase(destination.country());
    }
}
