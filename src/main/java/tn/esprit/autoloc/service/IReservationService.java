package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.ReservationDto;
import java.util.List;

public interface IReservationService {
    ReservationDto add(ReservationDto reservation);
    List<ReservationDto> getAll();
    ReservationDto getById(Long id);
    ReservationDto update(ReservationDto reservation);
    void delete(Long id);
}
