package tn.esprit.autoloc.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEquipementRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;
import tn.esprit.autoloc.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.autoloc.web.dto.VehiculeDto;
import tn.esprit.autoloc.web.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.web.dto.VehiculeResponseDTO;
import tn.esprit.autoloc.web.dto.VehiculeResumeDTO;
import tn.esprit.autoloc.web.mapper.DtoMapper;
import tn.esprit.autoloc.web.mapper.VehiculeMapper;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;
    private final VehiculeMapper vehiculeMapper;

    @Override
    @Transactional(readOnly = true)
    public VehiculeResponseDTO findById(Long id) {
        Vehicule vehicule = vehiculeRepository.findByIdWithAgenceAndEquipements(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findAll() {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findAll());
    }

    @Override
    @Transactional
    public VehiculeResponseDTO create(VehiculeRequestDTO dto) {
        if (vehiculeRepository.existsByImmatriculation(dto.immatriculation())) {
            throw new IllegalStateException("Un véhicule avec l'immatriculation " + dto.immatriculation() + " existe déjà");
        }
        Agence agence = findAgence(dto.agenceId());
        Vehicule vehicule = vehiculeMapper.toEntity(dto);
        vehicule.setAgence(agence);
        return vehiculeMapper.toDto(vehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByMarque(String marque) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByMarque(marque));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByCategorieAndStatut(categorie, statut));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByTarifBetween(BigDecimal min, BigDecimal max) {
        return vehiculeMapper.toResumeDtoList(
                vehiculeRepository.findByTarifJournalierBetweenOrderByTarifJournalierAsc(min, max)
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByModeleContaining(String keyword) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByModeleContainingIgnoreCase(keyword));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByCategorieIn(categories));
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByImmatriculation(String immatriculation) {
        return vehiculeRepository.existsByImmatriculation(immatriculation);
    }

    @Override
    @Transactional(readOnly = true)
    public long countByStatut(StatutVehicule statut) {
        return vehiculeRepository.countByStatut(statut);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findTop3Cheapest() {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findTop3ByOrderByTarifJournalierAsc());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByAgenceId(Long agenceId) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByAgenceIdAgence(agenceId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findWithoutAgence() {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByAgenceIsNull());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByAgenceVille(String ville) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByAgenceVille(ville));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByEquipementLibelle(String libelle) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByEquipementLibelle(libelle));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByMinimumEquipements(long minEquipements) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findByMinimumEquipements(minEquipements));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findReservedByClientId(Long clientId) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findReservedByClientId(clientId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findNeverReserved() {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findNeverReserved());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findInMaintenanceAtDate(LocalDate date) {
        return vehiculeMapper.toResumeDtoList(vehiculeRepository.findInMaintenanceAtDate(date));
    }

    @Override
    @Transactional(readOnly = true)
    public List<NbVehiculesAgenceDTO> countVehiculesByAgence() {
        return vehiculeRepository.countVehiculesByAgence();
    }

    @Override
    @Transactional
    public VehiculeDto update(VehiculeDto dto) {
        if (dto.getIdVehicule() == null) {
            throw new IllegalArgumentException("idVehicule est obligatoire pour la mise à jour");
        }
        Vehicule existing = findVehicule(dto.getIdVehicule());
        DtoMapper.copyFields(dto, existing);
        if (dto.getAgenceId() != null) {
            existing.setAgence(findAgence(dto.getAgenceId()));
        }
        if (dto.getEquipementIds() != null) {
            for (Equipement eq : new HashSet<>(existing.getEquipements())) {
                existing.removeEquipement(eq);
            }
            applyEquipements(dto.getEquipementIds(), existing);
        }
        return DtoMapper.toDto(vehiculeRepository.save(existing));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!vehiculeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Vehicule", id);
        }
        vehiculeRepository.deleteById(id);
    }

    @Override
    @Transactional
    public VehiculeDto assignAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = findVehicule(idVehicule);
        Agence agence = findAgence(idAgence);
        vehicule.setAgence(agence);
        return DtoMapper.toDto(vehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional
    public VehiculeDto assignEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = findVehicule(idVehicule);
        Equipement equipement = findEquipement(idEquipement);
        vehicule.addEquipement(equipement);
        return DtoMapper.toDto(vehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional
    public VehiculeDto unassignEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = findVehicule(idVehicule);
        Equipement equipement = findEquipement(idEquipement);
        vehicule.removeEquipement(equipement);
        return DtoMapper.toDto(vehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional
    public VehiculeDto addAndAssignAgence(VehiculeDto dto, Long idAgence) {
        Agence agence = findAgence(idAgence);
        Vehicule vehicule = new Vehicule();
        DtoMapper.copyFields(dto, vehicule);
        vehicule.setAgence(agence);
        applyEquipements(dto.getEquipementIds(), vehicule);
        return DtoMapper.toDto(vehiculeRepository.save(vehicule));
    }

    private void applyEquipements(Set<Long> equipementIds, Vehicule vehicule) {
        if (equipementIds == null) {
            return;
        }
        for (Long idEquipement : equipementIds) {
            vehicule.addEquipement(findEquipement(idEquipement));
        }
    }

    private Vehicule findVehicule(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
    }

    private Agence findAgence(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", id));
    }

    private Equipement findEquipement(Long id) {
        return equipementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", id));
    }
}
