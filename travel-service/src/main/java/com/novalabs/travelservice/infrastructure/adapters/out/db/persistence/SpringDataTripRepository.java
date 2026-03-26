package com.novalabs.travelservice.infrastructure.adapters.out.db.persistence;

import com.novalabs.travelservice.infrastructure.adapters.out.db.entities.TripEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataTripRepository extends JpaRepository<TripEntity, String> {
}
