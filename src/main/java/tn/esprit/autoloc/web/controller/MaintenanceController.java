package tn.esprit.autoloc.web.controller;

import tn.esprit.autoloc.service.IMaintenanceService;
import tn.esprit.autoloc.web.dto.MaintenanceDto;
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
@RequestMapping("/api/maintenances")
@RequiredArgsConstructor
public class MaintenanceController {

    private final IMaintenanceService maintenanceService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MaintenanceDto add(@RequestBody MaintenanceDto maintenance) {
        return maintenanceService.add(maintenance);
    }

    @GetMapping
    public List<MaintenanceDto> getAll() {
        return maintenanceService.getAll();
    }

    @GetMapping("/{id}")
    public MaintenanceDto getById(@PathVariable Long id) {
        return maintenanceService.getById(id);
    }

    @PutMapping
    public MaintenanceDto update(@RequestBody MaintenanceDto maintenance) {
        return maintenanceService.update(maintenance);
    }

    @PutMapping("/{id}")
    public MaintenanceDto updateById(@PathVariable Long id, @RequestBody MaintenanceDto maintenance) {
        maintenance.setIdMaintenance(id);
        return maintenanceService.update(maintenance);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        maintenanceService.delete(id);
    }
}
