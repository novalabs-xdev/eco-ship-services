package com.novalabs.shippingservice.infrastructure.adapters.output.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "packages")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PackageEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String description;
    private String status;

    private double weightValue;
    private String weightUnit;

    private String originStreet;
    private String originCity;
    private String originZipCode;
    private String originCountry;

    private String destinationStreet;
    private String destinationCity;
    private String destinationZipCode;
    private String destinationCountry;
}
