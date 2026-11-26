package tn.esprit.autoloc.web.controller;

import tn.esprit.autoloc.service.IPaiementService;
import tn.esprit.autoloc.web.dto.PaiementDto;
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
@RequestMapping("/api/paiements")
@RequiredArgsConstructor
public class PaiementController {

    private final IPaiementService paiementService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PaiementDto add(@RequestBody PaiementDto paiement) {
        return paiementService.add(paiement);
    }

    @GetMapping
    public List<PaiementDto> getAll() {
        return paiementService.getAll();
    }

    @GetMapping("/{id}")
    public PaiementDto getById(@PathVariable Long id) {
        return paiementService.getById(id);
    }

    @PutMapping
    public PaiementDto update(@RequestBody PaiementDto paiement) {
        return paiementService.update(paiement);
    }

    @PutMapping("/{id}")
    public PaiementDto updateById(@PathVariable Long id, @RequestBody PaiementDto paiement) {
        paiement.setIdPaiement(id);
        return paiementService.update(paiement);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        paiementService.delete(id);
    }
}
