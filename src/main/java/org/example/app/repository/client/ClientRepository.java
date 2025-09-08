package org.example.app.repository.client;

import org.example.app.dto.ClientDtoRequest;
import org.example.app.entity.Client;
import org.example.app.repository.BaseRepository;

import java.util.List;
import java.util.Optional;

public interface ClientRepository extends BaseRepository<Client, ClientDtoRequest> {

    @Override
    boolean create(ClientDtoRequest request);

    @Override
    Optional<List<Client>> fetchAll();

    @Override
    Optional<Client> fetchById(Long id);

    @Override
    boolean update(Long id, ClientDtoRequest request);

    @Override
    boolean delete(Long id);
}
