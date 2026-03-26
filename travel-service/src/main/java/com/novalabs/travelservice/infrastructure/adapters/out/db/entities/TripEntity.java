package com.novalabs.travelservice.infrastructure.adapters.out.db.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "trips")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TripEntity {

    @Id
    private String id;

    private double originLat;
    private double originLon;
    private double destinationLat;
    private double destinationLon;
    private String transportMode;
    private double carbonKg;

}
