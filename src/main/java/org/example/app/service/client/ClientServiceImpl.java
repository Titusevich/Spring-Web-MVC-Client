package org.example.app.service.client;

import org.example.app.dto.ClientDtoRequest;
import org.example.app.entity.Client;
import org.example.app.repository.client.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class ClientServiceImpl implements ClientService {

    @Autowired
    private ClientRepository repository;

    @Override
    @Transactional
    public boolean create(ClientDtoRequest request) {
        return repository.create(request);
    }

    @Override
    @Transactional
    public List<Client> fetchAll() {
        return repository.fetchAll()
                .orElse(Collections.emptyList());
    }

    @Override
    @Transactional
    public Client fetchById(Long id) {
        return repository.fetchById(id)
                .orElse(null);
    }

    @Override
    @Transactional
    public boolean update(Long id, ClientDtoRequest request) {
        return repository.update(id, request);
    }

    @Override
    @Transactional
    public boolean delete(Long id) {
        Optional<Client> optional = repository.fetchById(id);
        if (optional.isPresent())
            return repository.delete(id);
        else return false;
    }
}
