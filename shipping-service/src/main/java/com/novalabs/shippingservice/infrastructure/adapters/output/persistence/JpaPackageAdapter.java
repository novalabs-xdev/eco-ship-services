package com.novalabs.shippingservice.infrastructure.adapters.output.persistence;

import com.novalabs.shippingservice.domain.model.ShippingPackage;
import com.novalabs.shippingservice.domain.port.out.PackageRepositoryPort;
import com.novalabs.shippingservice.infrastructure.adapters.output.entities.PackageEntity;
import com.novalabs.shippingservice.infrastructure.adapters.output.mapper.PackageMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class JpaPackageAdapter implements PackageRepositoryPort {

    private final SpringDataPackageRepository repository;
    private final PackageMapper mapper; // Injecté par Spring

    @Override
    public ShippingPackage save(ShippingPackage domainModel) {
        // 1. Mapper le Domaine vers l'Entité
        PackageEntity entity = mapper.toEntity(domainModel);

        // 2. Sauvegarder
        PackageEntity savedEntity = repository.save(entity);

        // 3. Re-mapper l'Entité vers le Domaine et retourner
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<ShippingPackage> findById(Long id) {
        return repository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<ShippingPackage> findAll() {
        return mapper.toDomainList(repository.findAll());
    }


    @Override
    public Page<ShippingPackage> findAll(Pageable pageable) {
        // repository.findAll(pageable) renvoie une Page<PackageEntity>
        return repository.findAll(pageable)
                .map(mapper::toDomain); // Transforme chaque entité de la page en domaine
    }

    @Override
    public boolean existsById(Long id) {
        return repository.existsById(id);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
