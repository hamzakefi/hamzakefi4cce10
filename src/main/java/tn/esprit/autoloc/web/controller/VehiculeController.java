package tn.esprit.autoloc.web.controller;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.autoloc.web.dto.VehiculeDto;
import tn.esprit.autoloc.web.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.web.dto.VehiculeResponseDTO;
import tn.esprit.autoloc.web.dto.VehiculeResumeDTO;

@RestController
@RequestMapping("/api/vehicules")
@RequiredArgsConstructor
@Tag(name = "VÃƒÂ©hicules", description = "Gestion du parc de vÃƒÂ©hicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeResponseDTO create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return vehiculeService.create(dto);
    }

    @GetMapping
    public List<VehiculeResumeDTO> findAll() {
        return vehiculeService.findAll();
    }

    @GetMapping("/{id}")
    public VehiculeResponseDTO findById(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @GetMapping("/marque/{marque}")
    public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @GetMapping("/categorie/{categorie}/statut/{statut}")
    public List<VehiculeResumeDTO> findByCategorieAndStatut(
            @PathVariable CategorieVehicule categorie,
            @PathVariable StatutVehicule statut) {
        return vehiculeService.findByCategorieAndStatut(categorie, statut);
    }

    @GetMapping("/tarif/{min}/{max}")
    public List<VehiculeResumeDTO> findByTarifBetween(
            @PathVariable BigDecimal min,
            @PathVariable BigDecimal max) {
        return vehiculeService.findByTarifBetween(min, max);
    }

    @GetMapping("/modele/{keyword}")
    public List<VehiculeResumeDTO> findByModeleContaining(@PathVariable String keyword) {
        return vehiculeService.findByModeleContaining(keyword);
    }

    @GetMapping("/categories/{categories}")
    public List<VehiculeResumeDTO> findByCategories(@PathVariable List<CategorieVehicule> categories) {
        return vehiculeService.findByCategories(categories);
    }

    @GetMapping("/exists/{immatriculation}")
    public boolean existsByImmatriculation(@PathVariable String immatriculation) {
        return vehiculeService.existsByImmatriculation(immatriculation);
    }

    @GetMapping("/count/statut/{statut}")
    public long countByStatut(@PathVariable StatutVehicule statut) {
        return vehiculeService.countByStatut(statut);
    }

    @GetMapping("/top3-moins-chers")
    public List<VehiculeResumeDTO> findTop3Cheapest() {
        return vehiculeService.findTop3Cheapest();
    }

    @GetMapping("/agence/{agenceId}")
    public List<VehiculeResumeDTO> findByAgenceId(@PathVariable Long agenceId) {
        return vehiculeService.findByAgenceId(agenceId);
    }

    @GetMapping("/sans-agence")
    public List<VehiculeResumeDTO> findWithoutAgence() {
        return vehiculeService.findWithoutAgence();
    }

    @GetMapping("/ville/{ville}")
    public List<VehiculeResumeDTO> findByAgenceVille(@PathVariable String ville) {
        return vehiculeService.findByAgenceVille(ville);
    }

    @GetMapping("/equipement/{libelle}")
    public List<VehiculeResumeDTO> findByEquipementLibelle(@PathVariable String libelle) {
        return vehiculeService.findByEquipementLibelle(libelle);
    }

    @GetMapping("/min-equipements/{min}")
    public List<VehiculeResumeDTO> findByMinimumEquipements(@PathVariable long min) {
        return vehiculeService.findByMinimumEquipements(min);
    }

    @GetMapping("/client/{clientId}")
    public List<VehiculeResumeDTO> findReservedByClientId(@PathVariable Long clientId) {
        return vehiculeService.findReservedByClientId(clientId);
    }

    @GetMapping("/jamais-reserves")
    public List<VehiculeResumeDTO> findNeverReserved() {
        return vehiculeService.findNeverReserved();
    }

    @GetMapping("/en-maintenance/{date}")
    public List<VehiculeResumeDTO> findInMaintenanceAtDate(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return vehiculeService.findInMaintenanceAtDate(date);
    }

    @GetMapping("/stats/par-agence")
    public List<NbVehiculesAgenceDTO> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }

    @PutMapping
    public VehiculeDto update(@RequestBody VehiculeDto vehicule) {
        return vehiculeService.update(vehicule);
    }

    @PutMapping("/{id}")
    public VehiculeDto updateById(@PathVariable Long id, @RequestBody VehiculeDto vehicule) {
        vehicule.setIdVehicule(id);
        return vehiculeService.update(vehicule);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        vehiculeService.delete(id);
    }

    @PutMapping("/{idVehicule}/agence/{idAgence}")
    public VehiculeDto assignAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.assignAgence(idVehicule, idAgence);
    }

    @PutMapping("/{idVehicule}/equipements/{idEquipement}")
    public VehiculeDto assignEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.assignEquipement(idVehicule, idEquipement);
    }

    @DeleteMapping("/{idVehicule}/equipements/{idEquipement}")
    public VehiculeDto unassignEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.unassignEquipement(idVehicule, idEquipement);
    }

    @PostMapping("/agence/{idAgence}")
    @ResponseStatus(HttpStatus.CREATED)
    public VehiculeDto addAndAssignAgence(@RequestBody VehiculeDto vehicule, @PathVariable Long idAgence) {
        return vehiculeService.addAndAssignAgence(vehicule, idAgence);
    }
}
