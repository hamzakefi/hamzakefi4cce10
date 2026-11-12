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
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.service.IContratService;

import java.util.List;

@Tag(name = "Contrats", description = "Gestion des contrats de location (composition avec Paiements)")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/contrats")
public class ContratController {

    private final IContratService contratService;

    @Operation(summary = "Lister tous les contrats",
               description = "Retourne les contrats avec leurs paiements imbriqués.")
    @ApiResponse(responseCode = "200", description = "Liste des contrats retournée avec succès")
    @GetMapping
    public ResponseEntity<List<Contrat>> getAll() {
        return ResponseEntity.ok(contratService.findAll());
    }

    @Operation(summary = "Consulter un contrat par identifiant")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Contrat trouvé"),
        @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Contrat> getById(
            @Parameter(description = "Identifiant du contrat") @PathVariable Long id) {
        return ResponseEntity.ok(contratService.findById(id));
    }

    @Operation(summary = "Créer un nouveau contrat",
               description = "Un POST avec un identifiant fourni retourne 400. Les paiements sont créés en cascade.")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Contrat créé avec succès"),
        @ApiResponse(responseCode = "400", description = "Données invalides (identifiant fourni ou montant négatif)")
    })
    @PostMapping
    public ResponseEntity<Contrat> create(@RequestBody Contrat contrat) {
        return ResponseEntity.status(HttpStatus.CREATED).body(contratService.create(contrat));
    }

    @Operation(summary = "Modifier un contrat existant")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Contrat mis à jour avec succès"),
        @ApiResponse(responseCode = "400", description = "Données invalides (montant négatif)"),
        @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Contrat> update(
            @Parameter(description = "Identifiant du contrat") @PathVariable Long id,
            @RequestBody Contrat contrat) {
        return ResponseEntity.ok(contratService.update(id, contrat));
    }

    @Operation(summary = "Supprimer un contrat par identifiant",
               description = "La suppression est en cascade : tous les paiements associés sont également supprimés.")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Contrat (et ses paiements) supprimé avec succès"),
        @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @Parameter(description = "Identifiant du contrat") @PathVariable Long id) {
        contratService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
