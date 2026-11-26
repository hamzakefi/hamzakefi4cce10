package tn.esprit.autoloc.web.controller;

import tn.esprit.autoloc.service.IEquipementService;
import tn.esprit.autoloc.web.dto.EquipementDto;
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
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/equipements")
@RequiredArgsConstructor
public class EquipementController {

    private final IEquipementService equipementService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EquipementDto add(@RequestBody EquipementDto equipement) {
        return equipementService.add(equipement);
    }

    @GetMapping
    public List<EquipementDto> getAll() {
        return equipementService.getAll();
    }

    @GetMapping("/{id}")
    public EquipementDto getById(@PathVariable Long id) {
        return equipementService.getById(id);
    }

    @PutMapping
    public EquipementDto update(@RequestBody EquipementDto equipement) {
        return equipementService.update(equipement);
    }

    @PutMapping("/{id}")
    public EquipementDto updateById(@PathVariable Long id, @RequestBody EquipementDto equipement) {
        equipement.setIdEquipement(id);
        return equipementService.update(equipement);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        equipementService.delete(id);
    }
}
