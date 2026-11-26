package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.EquipementDto;
import java.util.List;

public interface IEquipementService {
    EquipementDto add(EquipementDto equipement);
    List<EquipementDto> getAll();
    EquipementDto getById(Long id);
    EquipementDto update(EquipementDto equipement);
    void delete(Long id);
}
