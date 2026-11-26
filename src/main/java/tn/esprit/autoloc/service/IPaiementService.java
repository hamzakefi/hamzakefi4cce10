package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.PaiementDto;
import java.util.List;

public interface IPaiementService {
    PaiementDto add(PaiementDto paiement);
    List<PaiementDto> getAll();
    PaiementDto getById(Long id);
    PaiementDto update(PaiementDto paiement);
    void delete(Long id);
}
