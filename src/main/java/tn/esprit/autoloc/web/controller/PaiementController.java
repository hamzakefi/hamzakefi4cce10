package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.service.IPaiementService;

import java.util.List;

/**
 * Contrôleur Paiement en LECTURE SEULE.
 * Les paiements sont créés exclusivement via POST /api/contrats (CascadeType.ALL).
 * Tout POST, PUT ou DELETE sur /api/paiements retourne 405 Method Not Allowed.
 */
@Tag(name = "Paiements", description = "Lecture seule — les paiements sont gérés via les contrats")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/paiements")
public class PaiementController {

    private final IPaiementService paiementService;

    @Operation(summary = "Lister tous les paiements")
    @ApiResponse(responseCode = "200", description = "Liste des paiements retournée avec succès")
    @GetMapping
    public ResponseEntity<List<Paiement>> getAll() {
        return ResponseEntity.ok(paiementService.findAll());
    }

    @Operation(summary = "Consulter un paiement par identifiant")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Paiement trouvé"),
        @ApiResponse(responseCode = "404", description = "Paiement introuvable")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Paiement> getById(
            @Parameter(description = "Identifiant du paiement") @PathVariable Long id) {
        return ResponseEntity.ok(paiementService.findById(id));
    }

    // POST, PUT, DELETE ne sont PAS mappés.
    // Spring retourne automatiquement 405 Method Not Allowed pour tout autre verbe HTTP
    // non déclaré sur ce chemin.
}
