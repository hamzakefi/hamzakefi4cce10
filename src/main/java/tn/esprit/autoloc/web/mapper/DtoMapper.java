package tn.esprit.autoloc.web.mapper;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.AgenceDto;
import tn.esprit.autoloc.web.dto.ClientDto;
import tn.esprit.autoloc.web.dto.ContratDto;
import tn.esprit.autoloc.web.dto.EmployeDto;
import tn.esprit.autoloc.web.dto.EquipementDto;
import tn.esprit.autoloc.web.dto.MaintenanceDto;
import tn.esprit.autoloc.web.dto.PaiementDto;
import tn.esprit.autoloc.web.dto.ReservationDto;
import tn.esprit.autoloc.web.dto.VehiculeDto;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;
public final class DtoMapper {

    private DtoMapper() {}

    public static AgenceDto toDto(Agence entity) {
        if (entity == null) {
            return null;
        }
        return new AgenceDto(
                entity.getIdAgence(),
                entity.getNom(),
                entity.getVille(),
                entity.getAdresse(),
                entity.getTelephone()
        );
    }

    public static void copyFields(AgenceDto dto, Agence entity) {
        entity.setNom(dto.getNom());
        entity.setVille(dto.getVille());
        entity.setAdresse(dto.getAdresse());
        entity.setTelephone(dto.getTelephone());
    }

    public static ClientDto toDto(Client entity) {
        if (entity == null) {
            return null;
        }
        return new ClientDto(
                entity.getIdClient(),
                entity.getNom(),
                entity.getPrenom(),
                entity.getEmail(),
                entity.getTelephone(),
                entity.getNumPermis(),
                entity.getDateInscription()
        );
    }

    public static void copyFields(ClientDto dto, Client entity) {
        entity.setNom(dto.getNom());
        entity.setPrenom(dto.getPrenom());
        entity.setEmail(dto.getEmail());
        entity.setTelephone(dto.getTelephone());
        entity.setNumPermis(dto.getNumPermis());
        entity.setDateInscription(dto.getDateInscription());
    }

    public static EquipementDto toDto(Equipement entity) {
        if (entity == null) {
            return null;
        }
        return new EquipementDto(
                entity.getIdEquipement(),
                entity.getLibelle()
        );
    }

    public static void copyFields(EquipementDto dto, Equipement entity) {
        entity.setLibelle(dto.getLibelle());
    }

    public static EmployeDto toDto(Employe entity) {
        if (entity == null) {
            return null;
        }
        Long agenceId = entity.getAgence() != null ? entity.getAgence().getIdAgence() : null;
        return new EmployeDto(
                entity.getIdEmploye(),
                entity.getNom(),
                entity.getPrenom(),
                entity.getRole(),
                agenceId
        );
    }

    public static void copyFields(EmployeDto dto, Employe entity) {
        entity.setNom(dto.getNom());
        entity.setPrenom(dto.getPrenom());
        entity.setRole(dto.getRole());
    }

    public static VehiculeDto toDto(Vehicule entity) {
        if (entity == null) {
            return null;
        }
        Long agenceId = entity.getAgence() != null ? entity.getAgence().getIdAgence() : null;
        Set<Long> equipementIds = entity.getEquipements() == null
                ? new LinkedHashSet<>()
                : entity.getEquipements().stream()
                        .map(Equipement::getIdEquipement)
                        .collect(Collectors.toCollection(LinkedHashSet::new));
        return new VehiculeDto(
                entity.getIdVehicule(),
                entity.getImmatriculation(),
                entity.getMarque(),
                entity.getModele(),
                entity.getCategorie(),
                entity.getTarifJournalier(),
                entity.getStatut(),
                agenceId,
                equipementIds
        );
    }

    public static void copyFields(VehiculeDto dto, Vehicule entity) {
        entity.setImmatriculation(dto.getImmatriculation());
        entity.setMarque(dto.getMarque());
        entity.setModele(dto.getModele());
        entity.setCategorie(dto.getCategorie());
        entity.setTarifJournalier(dto.getTarifJournalier());
        entity.setStatut(dto.getStatut());
    }

    public static MaintenanceDto toDto(Maintenance entity) {
        if (entity == null) {
            return null;
        }
        Long vehiculeId = entity.getVehicule() != null ? entity.getVehicule().getIdVehicule() : null;
        return new MaintenanceDto(
                entity.getIdMaintenance(),
                entity.getDateDebut(),
                entity.getDateFin(),
                entity.getDescription(),
                vehiculeId
        );
    }

    public static void copyFields(MaintenanceDto dto, Maintenance entity) {
        entity.setDateDebut(dto.getDateDebut());
        entity.setDateFin(dto.getDateFin());
        entity.setDescription(dto.getDescription());
    }

    public static ReservationDto toDto(Reservation entity) {
        if (entity == null) {
            return null;
        }
        Long vehiculeId = entity.getVehicule() != null ? entity.getVehicule().getIdVehicule() : null;
        Long clientId = entity.getClient() != null ? entity.getClient().getIdClient() : null;
        return new ReservationDto(
                entity.getIdReservation(),
                entity.getDateDebut(),
                entity.getDateFin(),
                entity.getStatut(),
                vehiculeId,
                clientId
        );
    }

    public static void copyFields(ReservationDto dto, Reservation entity) {
        entity.setDateDebut(dto.getDateDebut());
        entity.setDateFin(dto.getDateFin());
        entity.setStatut(dto.getStatut());
    }

    public static PaiementDto toDto(Paiement entity) {
        if (entity == null) {
            return null;
        }
        Long contratId = entity.getContrat() != null ? entity.getContrat().getIdContrat() : null;
        return new PaiementDto(
                entity.getIdPaiement(),
                entity.getMontant(),
                entity.getDatePaiement(),
                entity.getModePaiement(),
                contratId
        );
    }

    public static void copyFields(PaiementDto dto, Paiement entity) {
        entity.setMontant(dto.getMontant());
        entity.setDatePaiement(dto.getDatePaiement());
        entity.setModePaiement(dto.getModePaiement());
    }

    public static ContratDto toDto(Contrat entity) {
        if (entity == null) {
            return null;
        }
        Long reservationId = entity.getReservation() != null ? entity.getReservation().getIdReservation() : null;
        Set<PaiementDto> paiements = entity.getPaiements() == null
                ? new LinkedHashSet<>()
                : entity.getPaiements().stream()
                        .map(DtoMapper::toDto)
                        .collect(Collectors.toCollection(LinkedHashSet::new));
        return new ContratDto(
                entity.getIdContrat(),
                entity.getDateSignature(),
                entity.getMontantTotal(),
                entity.isValide(),
                reservationId,
                paiements
        );
    }

    public static void copyFields(ContratDto dto, Contrat entity) {
        entity.setDateSignature(dto.getDateSignature());
        entity.setMontantTotal(dto.getMontantTotal());
        entity.setValide(dto.isValide());
    }
}

