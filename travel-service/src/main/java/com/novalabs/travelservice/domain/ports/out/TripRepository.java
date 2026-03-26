package com.novalabs.travelservice.domain.ports.out;

import com.novalabs.travelservice.domain.model.Trip;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface TripRepository {
    Trip save(Trip trip);

    Optional<Trip> findById(String tripId);

    List<Trip> findAll();

    Page<Trip> findAll(Pageable pageable);

    boolean existsById(String id);

    void deleteById(String id);

}
