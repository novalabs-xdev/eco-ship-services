package com.novalabs.shippingservice.infrastructure.adapters.output.mapper;

import com.novalabs.shippingservice.domain.model.PackageStatus;
import com.novalabs.shippingservice.domain.model.ShippingPackage;
import com.novalabs.shippingservice.domain.model.valueobjects.Address;
import com.novalabs.shippingservice.domain.model.valueobjects.Weight;
import com.novalabs.shippingservice.infrastructure.adapters.output.entities.PackageEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PackageMapper {

    // Transforme l'entité DB en objet métier
    public ShippingPackage toDomain(PackageEntity entity) {
        if (entity == null) return null;

        return ShippingPackage.builder()
                .id(entity.getId())
                .description(entity.getDescription())
                .destination(Address.builder()
                        .city(entity.getDestinationCity())
                        .country(entity.getDestinationCountry())
                        .zipCode(entity.getDestinationZipCode())
                        .street(entity.getDestinationStreet())
                        .build())
                .status(PackageStatus.valueOf(entity.getStatus()))
                .weight(Weight.builder()
                        .unit(entity.getWeightUnit())
                        .value(entity.getWeightValue())
                        .build())
                .origin(Address.builder()
                        .city(entity.getOriginCity())
                        .country(entity.getOriginCountry())
                        .zipCode(entity.getOriginZipCode())
                        .street(entity.getOriginStreet())
                        .build())
                .build();
    }

    // Transforme l'objet métier en entité DB

    public PackageEntity toEntity(ShippingPackage domain) {
        if (domain == null) return null;
        return PackageEntity.builder()
                .id(domain.getId())
                .description(domain.getDescription())
                .status(domain.getStatus().name())
//                Destination
                .destinationStreet(domain.getDestination().street())
                .destinationZipCode(domain.getDestination().zipCode())
                .destinationCity(domain.getDestination().city())
                .destinationCountry(domain.getDestination().country())
//                Origin
                .originStreet(domain.getOrigin().street())
                .originZipCode(domain.getOrigin().zipCode())
                .originCity(domain.getOrigin().city())
                .originCountry(domain.getOrigin().country())
//                Weight
                .weightUnit(domain.getWeight().unit())
                .weightValue(domain.getWeight().value())
                .build();
    }

    // Pour les listes
    public List<ShippingPackage> toDomainList(List<PackageEntity> entities) {
        return entities == null ? null : entities.stream().map(this::toDomain).toList();
    }
}
