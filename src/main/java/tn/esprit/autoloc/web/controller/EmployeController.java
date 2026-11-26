package tn.esprit.autoloc.web.controller;

import tn.esprit.autoloc.service.IEmployeService;
import tn.esprit.autoloc.web.dto.EmployeDto;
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
@RequestMapping("/api/employes")
@RequiredArgsConstructor
public class EmployeController {

    private final IEmployeService employeService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeDto add(@RequestBody EmployeDto employe) {
        return employeService.add(employe);
    }

    @GetMapping
    public List<EmployeDto> getAll() {
        return employeService.getAll();
    }

    @GetMapping("/{id}")
    public EmployeDto getById(@PathVariable Long id) {
        return employeService.getById(id);
    }

    @PutMapping
    public EmployeDto update(@RequestBody EmployeDto employe) {
        return employeService.update(employe);
    }

    @PutMapping("/{id}")
    public EmployeDto updateById(@PathVariable Long id, @RequestBody EmployeDto employe) {
        employe.setIdEmploye(id);
        return employeService.update(employe);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        employeService.delete(id);
    }
}
