package tn.esprit.autoloc.service;

import tn.esprit.autoloc.web.dto.ClientDto;
import java.util.List;

public interface IClientService {
    ClientDto add(ClientDto client);
    List<ClientDto> getAll();
    ClientDto getById(Long id);
    ClientDto update(ClientDto client);
    void delete(Long id);
}
