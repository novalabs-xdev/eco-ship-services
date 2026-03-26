package com.novalabs.travelservice.infrastructure.adapters.out.db.persistence;

import com.novalabs.travelservice.domain.model.Trip;
import com.novalabs.travelservice.domain.ports.out.TripRepository;
import com.novalabs.travelservice.infrastructure.adapters.out.db.entities.TripEntity;
import com.novalabs.travelservice.infrastructure.adapters.out.db.mapper.TripMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class JpaTripAdapter implements TripRepository {

    private final SpringDataTripRepository repository;
    private final TripMapper mapper; // Injecté par Spring

    @Override
    public Trip save(Trip domainModel) {
        // 1. Mapper le Domaine vers l'Entité
        TripEntity entity = mapper.toEntity(domainModel);

        // 2. Sauvegarder
        TripEntity savedEntity = repository.save(entity);

        // 3. Re-mapper l'Entité vers le Domaine et retourner
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Trip> findById(String id) {
        return repository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Trip> findAll() {
        return mapper.toDomainList(repository.findAll());
    }


    @Override
    public Page<Trip> findAll(Pageable pageable) {
        // repository.findAll(pageable) renvoie une Page<PackageEntity>
        return repository.findAll(pageable)
                .map(mapper::toDomain); // Transforme chaque entité de la page en domaine
    }

    @Override
    public boolean existsById(String id) {
        return repository.existsById(id);
    }

    @Override
    public void deleteById(String id) {
        repository.deleteById(id);
    }
}
