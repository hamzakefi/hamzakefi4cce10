package tn.esprit.autoloc.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.autoloc.web.dto.VehiculeDto;
import tn.esprit.autoloc.web.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.web.dto.VehiculeResponseDTO;
import tn.esprit.autoloc.web.dto.VehiculeResumeDTO;

public interface IVehiculeService {
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResumeDTO> findAll();
    VehiculeResponseDTO create(VehiculeRequestDTO dto);
    List<VehiculeResumeDTO> findByMarque(String marque);
    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<VehiculeResumeDTO> findByTarifBetween(BigDecimal min, BigDecimal max);
    List<VehiculeResumeDTO> findByModeleContaining(String keyword);
    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<VehiculeResumeDTO> findTop3Cheapest();
    List<VehiculeResumeDTO> findByAgenceId(Long agenceId);
    List<VehiculeResumeDTO> findWithoutAgence();
    List<VehiculeResumeDTO> findByAgenceVille(String ville);
    List<VehiculeResumeDTO> findByEquipementLibelle(String libelle);
    List<VehiculeResumeDTO> findByMinimumEquipements(long minEquipements);
    List<VehiculeResumeDTO> findReservedByClientId(Long clientId);
    List<VehiculeResumeDTO> findNeverReserved();
    List<VehiculeResumeDTO> findInMaintenanceAtDate(LocalDate date);
    List<NbVehiculesAgenceDTO> countVehiculesByAgence();
    VehiculeDto update(VehiculeDto vehicule);
    void delete(Long id);
    VehiculeDto assignAgence(Long idVehicule, Long idAgence);
    VehiculeDto assignEquipement(Long idVehicule, Long idEquipement);
    VehiculeDto unassignEquipement(Long idVehicule, Long idEquipement);
    VehiculeDto addAndAssignAgence(VehiculeDto vehicule, Long idAgence);
}
