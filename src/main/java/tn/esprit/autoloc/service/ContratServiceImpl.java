package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IContratRepository;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.web.dto.ContratDto;
import tn.esprit.autoloc.web.dto.PaiementDto;
import tn.esprit.autoloc.web.mapper.DtoMapper;
import java.math.BigDecimal;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ContratServiceImpl implements IContratService {

    private final IContratRepository contratRepository;
    private final IReservationRepository reservationRepository;

    @Override
    @Transactional
    public ContratDto add(ContratDto dto) {
        Contrat contrat = buildContratFromDto(dto);
        return DtoMapper.toDto(contratRepository.save(contrat));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ContratDto addWithPayments(ContratDto dto) {
        Contrat contrat = buildContratFromDto(dto);
        Contrat saved = contratRepository.save(contrat);

        BigDecimal somme = BigDecimal.ZERO;
        for (Paiement paiement : saved.getPaiements()) {
            if (paiement.getMontant() == null) {
                throw new IllegalArgumentException("Chaque paiement doit avoir un montant");
            }
            somme = somme.add(paiement.getMontant());
        }
        if (saved.getMontantTotal() == null || somme.compareTo(saved.getMontantTotal()) != 0) {
            throw new IllegalStateException(
                    "Somme des paiements (" + somme + ") diffÃ©rente du montant total ("
                            + saved.getMontantTotal() + "). Transaction annulÃ©e.");
        }
        return DtoMapper.toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContratDto> getAll() {
        return contratRepository.findAll().stream()
                .map(DtoMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ContratDto getById(Long id) {
        return DtoMapper.toDto(findContrat(id));
    }

    @Override
    @Transactional
    public ContratDto update(ContratDto dto) {
        if (dto.getIdContrat() == null) {
            throw new IllegalArgumentException("idContrat est obligatoire pour la mise Ã  jour");
        }
        Contrat existing = findContrat(dto.getIdContrat());
        DtoMapper.copyFields(dto, existing);
        if (dto.getReservationId() != null) {
            existing.setReservation(findReservation(dto.getReservationId()));
        }
        if (dto.getPaiements() != null) {
            existing.getPaiements().clear();
            attachPayments(dto, existing);
        }
        return DtoMapper.toDto(contratRepository.save(existing));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!contratRepository.existsById(id)) {
            throw new ResourceNotFoundException("Contrat", id);
        }
        contratRepository.deleteById(id);
    }

    private Contrat buildContratFromDto(ContratDto dto) {
        if (dto.getReservationId() == null) {
            throw new IllegalArgumentException("La rÃ©servation est obligatoire");
        }
        Contrat contrat = new Contrat();
        DtoMapper.copyFields(dto, contrat);
        contrat.setReservation(findReservation(dto.getReservationId()));
        attachPayments(dto, contrat);
        return contrat;
    }

    private void attachPayments(ContratDto dto, Contrat contrat) {
        if (dto.getPaiements() == null) {
            return;
        }
        for (PaiementDto paiementDto : dto.getPaiements()) {
            Paiement paiement = new Paiement();
            DtoMapper.copyFields(paiementDto, paiement);
            contrat.addPaiement(paiement);
        }
    }

    private Contrat findContrat(Long id) {
        return contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", id));
    }

    private Reservation findReservation(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
    }
}
