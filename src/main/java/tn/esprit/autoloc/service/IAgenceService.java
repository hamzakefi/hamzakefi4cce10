package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.AgenceDto;
import java.util.List;

public interface IAgenceService {
    AgenceDto add(AgenceDto agence);
    List<AgenceDto> getAll();
    AgenceDto getById(Long id);
    AgenceDto update(AgenceDto agence);
    void delete(Long id);
    AgenceDto getByNom(String nom);
    List<AgenceDto> getByVilleAndAdresse(String ville, String adresse);
}
