package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.EmployeDto;
import java.util.List;

public interface IEmployeService {
    EmployeDto add(EmployeDto employe);
    List<EmployeDto> getAll();
    EmployeDto getById(Long id);
    EmployeDto update(EmployeDto employe);
    void delete(Long id);
}
