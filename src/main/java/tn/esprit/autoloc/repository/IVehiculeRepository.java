package tn.esprit.autoloc.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.NbVehiculesAgenceDTO;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    List<Vehicule> findByMarque(String marque);
    List<Vehicule> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<Vehicule> findByTarifJournalierBetweenOrderByTarifJournalierAsc(BigDecimal min, BigDecimal max);
    List<Vehicule> findByModeleContainingIgnoreCase(String keyword);
    List<Vehicule> findByCategorieIn(List<CategorieVehicule> categories);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<Vehicule> findTop3ByOrderByTarifJournalierAsc();
    List<Vehicule> findByAgenceIdAgence(Long agenceId);
    List<Vehicule> findByAgenceIsNull();
    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE LOWER(a.ville) = LOWER(:ville)")
    List<Vehicule> findByAgenceVille(@Param("ville") String ville);
    @Query("SELECT DISTINCT v FROM Vehicule v JOIN v.equipements e WHERE LOWER(e.libelle) = LOWER(:libelle)")
    List<Vehicule> findByEquipementLibelle(@Param("libelle") String libelle);
    @Query("SELECT v FROM Vehicule v JOIN v.equipements e GROUP BY v HAVING COUNT(e) >= :minEquipements")
    List<Vehicule> findByMinimumEquipements(@Param("minEquipements") long minEquipements);
    @Query("SELECT DISTINCT v FROM Vehicule v JOIN v.reservations r JOIN r.client c WHERE c.idClient = :clientId")
    List<Vehicule> findReservedByClientId(@Param("clientId") Long clientId);

    @Query("SELECT v FROM Vehicule v LEFT JOIN v.reservations r WHERE r IS NULL")
    List<Vehicule> findNeverReserved();

    @Query("SELECT DISTINCT v FROM Vehicule v JOIN v.maintenances m WHERE m.dateDebut <= :date AND (m.dateFin IS NULL OR m.dateFin >= :date)")
    List<Vehicule> findInMaintenanceAtDate(@Param("date") LocalDate date);

    @Query("SELECT DISTINCT v FROM Vehicule v LEFT JOIN FETCH v.agence LEFT JOIN FETCH v.equipements WHERE v.idVehicule = :id")
    Optional<Vehicule> findByIdWithAgenceAndEquipements(@Param("id") Long id);

    @Query("SELECT new tn.esprit.autoloc.web.dto.NbVehiculesAgenceDTO(a.nom, COUNT(v)) FROM Vehicule v JOIN v.agence a GROUP BY a.idAgence, a.nom")
    List<NbVehiculesAgenceDTO> countVehiculesByAgence();
}
