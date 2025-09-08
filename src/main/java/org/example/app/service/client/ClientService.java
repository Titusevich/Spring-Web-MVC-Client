package org.example.app.service.client;

import org.example.app.dto.ClientDtoRequest;
import org.example.app.entity.Client;
import org.example.app.service.BaseService;

import java.util.List;

public interface ClientService extends BaseService<Client, ClientDtoRequest> {

    @Override
    boolean create(ClientDtoRequest request);

    @Override
    List<Client> fetchAll();

    @Override
    Client fetchById(Long id);

    @Override
    boolean update(Long id, ClientDtoRequest request);

    @Override
    boolean delete(Long id);
}
