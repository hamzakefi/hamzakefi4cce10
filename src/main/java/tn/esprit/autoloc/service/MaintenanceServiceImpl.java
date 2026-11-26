package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.repository.IMaintenanceRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;
import tn.esprit.autoloc.web.dto.MaintenanceDto;
import tn.esprit.autoloc.web.mapper.DtoMapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MaintenanceServiceImpl implements IMaintenanceService {

    private final IMaintenanceRepository maintenanceRepository;
    private final IVehiculeRepository vehiculeRepository;

    @Override
    @Transactional
    public MaintenanceDto add(MaintenanceDto dto) {
        if (dto.getVehiculeId() == null) {
            throw new IllegalArgumentException("vehiculeId est obligatoire");
        }
        Maintenance maintenance = new Maintenance();
        DtoMapper.copyFields(dto, maintenance);
        maintenance.setVehicule(findVehicule(dto.getVehiculeId()));
        return DtoMapper.toDto(maintenanceRepository.save(maintenance));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MaintenanceDto> getAll() {
        return maintenanceRepository.findAll().stream()
                .map(DtoMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public MaintenanceDto getById(Long id) {
        return DtoMapper.toDto(findMaintenance(id));
    }

    @Override
    @Transactional
    public MaintenanceDto update(MaintenanceDto dto) {
        if (dto.getIdMaintenance() == null) {
            throw new IllegalArgumentException("idMaintenance est obligatoire pour la mise Ã  jour");
        }
        Maintenance existing = findMaintenance(dto.getIdMaintenance());
        DtoMapper.copyFields(dto, existing);
        if (dto.getVehiculeId() != null) {
            existing.setVehicule(findVehicule(dto.getVehiculeId()));
        }
        return DtoMapper.toDto(maintenanceRepository.save(existing));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!maintenanceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Maintenance", id);
        }
        maintenanceRepository.deleteById(id);
    }

    private Maintenance findMaintenance(Long id) {
        return maintenanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Maintenance", id));
    }

    private Vehicule findVehicule(Long id) {
        return vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
    }
}
