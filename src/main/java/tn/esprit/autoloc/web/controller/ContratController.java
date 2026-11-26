package tn.esprit.autoloc.web.controller;

import tn.esprit.autoloc.service.IContratService;
import tn.esprit.autoloc.web.dto.ContratDto;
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
@RequestMapping("/api/contrats")
@RequiredArgsConstructor
public class ContratController {

    private final IContratService contratService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContratDto add(@RequestBody ContratDto contrat) {
        return contratService.add(contrat);
    }

    @PostMapping("/paiements")
    @ResponseStatus(HttpStatus.CREATED)
    public ContratDto addWithPayments(@RequestBody ContratDto contrat) {
        return contratService.addWithPayments(contrat);
    }

    @GetMapping
    public List<ContratDto> getAll() {
        return contratService.getAll();
    }

    @GetMapping("/{id}")
    public ContratDto getById(@PathVariable Long id) {
        return contratService.getById(id);
    }

    @PutMapping
    public ContratDto update(@RequestBody ContratDto contrat) {
        return contratService.update(contrat);
    }

    @PutMapping("/{id}")
    public ContratDto updateById(@PathVariable Long id, @RequestBody ContratDto contrat) {
        contrat.setIdContrat(id);
        return contratService.update(contrat);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        contratService.delete(id);
    }
}
