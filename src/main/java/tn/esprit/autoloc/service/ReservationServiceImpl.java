package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IClientRepository;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;
import tn.esprit.autoloc.web.dto.ReservationDto;
import tn.esprit.autoloc.web.mapper.DtoMapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    private final IReservationRepository reservationRepository;
    private final IVehiculeRepository vehiculeRepository;
    private final IClientRepository clientRepository;

    @Override
    @Transactional
    public ReservationDto add(ReservationDto dto) {
        if (dto.getVehiculeId() == null) {
            throw new IllegalArgumentException("vehiculeId est obligatoire");
        }
        if (dto.getClientId() == null) {
            throw new IllegalArgumentException("clientId est obligatoire");
        }
        Reservation reservation = new Reservation();
        DtoMapper.copyFields(dto, reservation);
        reservation.setVehicule(findVehicule(dto.getVehiculeId()));
        reservation.setClient(findClient(dto.getClientId()));
        return DtoMapper.toDto(reservationRepository.save(reservation));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationDto> getAll() {
        return reservationRepository.findAll().stream()
                .map(DtoMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ReservationDto getById(Long id) {
        return DtoMapper.toDto(findReservation(id));
    }

    @Override
    @Transactional
    public ReservationDto update(ReservationDto dto) {
        if (dto.getIdReservation() == null) {
            throw new IllegalArgumentException("idReservation est obligatoire pour la mise Ã  jour");
        }
        Reservation existing = findReservation(dto.getIdReservation());
        DtoMapper.copyFields(dto, existing);
        if (dto.getVehiculeId() != null) {
            existing.setVehicule(findVehicule(dto.getVehiculeId()));
        }
        if (dto.getClientId() != null) {
            existing.setClient(findClient(dto.getClientId()));
        }
        return DtoMapper.toDto(reservationRepository.save(existing));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Reservation", id);
        }
        reservationRepository.deleteById(id);
    }

    private Reservation findReservation(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
    }

    private Vehicule findVehicule(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
    }

    private Client findClient(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client", id));
    }
}
