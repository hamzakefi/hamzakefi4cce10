package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.ContratDto;
import java.util.List;

public interface IContratService {
    ContratDto add(ContratDto contrat);
    ContratDto addWithPayments(ContratDto contrat);
    List<ContratDto> getAll();
    ContratDto getById(Long id);
    ContratDto update(ContratDto contrat);
    void delete(Long id);
}
