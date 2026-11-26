package tn.esprit.autoloc.web.controller;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.service.IAgenceService;
import tn.esprit.autoloc.web.dto.AgenceDto;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/agences")
@RequiredArgsConstructor
public class AgenceController {

    private final IAgenceService agenceService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgenceDto add(@RequestBody AgenceDto agence) {
        return agenceService.add(agence);
    }

    @GetMapping
    public List<AgenceDto> getAll() {
        return agenceService.getAll();
    }

    @GetMapping("/{id}")
    public AgenceDto getById(@PathVariable Long id) {
        return agenceService.getById(id);
    }

    @PutMapping
    public AgenceDto update(@RequestBody AgenceDto agence) {
        return agenceService.update(agence);
    }

    @PutMapping("/{id}")
    public AgenceDto updateById(@PathVariable Long id, @RequestBody AgenceDto agence) {
        agence.setIdAgence(id);
        return agenceService.update(agence);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        agenceService.delete(id);
    }

    @GetMapping("/nom/{nom}")
    public AgenceDto getByNom(@PathVariable String nom) {
        return agenceService.getByNom(nom);
    }

    @GetMapping("/recherche")
    public List<AgenceDto> getByVilleAndAdresse(@RequestParam String ville, @RequestParam String adresse) {
        return agenceService.getByVilleAndAdresse(ville, adresse);
    }
}
