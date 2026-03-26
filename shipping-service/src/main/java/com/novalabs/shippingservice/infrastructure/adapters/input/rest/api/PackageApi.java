package com.novalabs.shippingservice.infrastructure.adapters.input.rest.api;

import com.novalabs.shippingservice.infrastructure.adapters.input.rest.dto.PackageRequest;
import com.novalabs.shippingservice.infrastructure.adapters.input.rest.dto.PackageResponse;
import com.novalabs.shippingservice.infrastructure.adapters.input.rest.dto.PatchPackageStatusRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Shipping Package", description = "Gestion des colis du service Eco-Ship")
public interface PackageApi {

    @Operation(
            summary = "Créer un nouveau colis",
            description = "Permet d'enregistrer un colis avec ses dimensions et adresses."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Colis créé avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides (ex: poids négatif)"),
            @ApiResponse(responseCode = "500", description = "Erreur interne du serveur")
    })
    PackageResponse create(@Valid @RequestBody PackageRequest request);


    @Operation(summary = "Récupérer tous les colis (Paginé)")
    Page<PackageResponse> findAll(Pageable pageable);

    @Operation(summary = "Récupérer un colis par son ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Colis trouvé"),
            @ApiResponse(responseCode = "404", description = "Colis inexistant")
    })
    PackageResponse findById(@PathVariable Long id);

    @Operation(summary = "Supprimer un colis")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void delete(@PathVariable Long id);


    @Operation(summary = "Mise à jour complète (Remplacement)")
    @PutMapping("/{id}")
    PackageResponse update(@PathVariable Long id, @Valid @RequestBody PackageRequest request);

    @Operation(summary = "Mise à jour partielle du statut")
    @PatchMapping("/{id}/status")
    PackageResponse patchStatus(@PathVariable Long id, @Valid @RequestBody PatchPackageStatusRequest request);


}
