package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.service.IMaintenanceService;

import java.util.List;

@Tag(name = "Maintenances", description = "Gestion des maintenances des véhicules")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/maintenances")
public class MaintenanceController {

    private final IMaintenanceService maintenanceService;

    @Operation(summary = "Lister toutes les maintenances")
    @ApiResponse(responseCode = "200", description = "Liste des maintenances retournée avec succès")
    @GetMapping
    public ResponseEntity<List<Maintenance>> getAll() {
        return ResponseEntity.ok(maintenanceService.findAll());
    }

    @Operation(summary = "Consulter une maintenance par identifiant")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Maintenance trouvée"),
        @ApiResponse(responseCode = "404", description = "Maintenance introuvable")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Maintenance> getById(
            @Parameter(description = "Identifiant de la maintenance") @PathVariable Long id) {
        return ResponseEntity.ok(maintenanceService.findById(id));
    }

    /**
     * Création d'une maintenance.
     * Le corps JSON doit référencer le véhicule, par exemple :
     * <pre>
     * {
     *   "dateDebut": "2025-01-10",
     *   "dateFin": "2025-01-15",
     *   "description": "Révision annuelle",
     *   "vehicule": {"idVehicule": 1}
     * }
     * </pre>
     */
    @Operation(summary = "Créer une nouvelle maintenance",
               description = "Le corps JSON doit contenir la référence vehicule (idVehicule).")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Maintenance créée avec succès"),
        @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @PostMapping
    public ResponseEntity<Maintenance> create(@RequestBody Maintenance maintenance) {
        return ResponseEntity.status(HttpStatus.CREATED).body(maintenanceService.create(maintenance));
    }

    @Operation(summary = "Modifier une maintenance existante")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Maintenance mise à jour avec succès"),
        @ApiResponse(responseCode = "400", description = "Données invalides"),
        @ApiResponse(responseCode = "404", description = "Maintenance introuvable")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Maintenance> update(
            @Parameter(description = "Identifiant de la maintenance") @PathVariable Long id,
            @RequestBody Maintenance maintenance) {
        return ResponseEntity.ok(maintenanceService.update(id, maintenance));
    }

    @Operation(summary = "Supprimer une maintenance par identifiant")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Maintenance supprimée avec succès"),
        @ApiResponse(responseCode = "404", description = "Maintenance introuvable")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @Parameter(description = "Identifiant de la maintenance") @PathVariable Long id) {
        maintenanceService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
