package org.example.app.repository.client;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.example.app.dto.ClientDtoRequest;
import org.example.app.entity.Client;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ClientRepositoryImpl implements ClientRepository {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public boolean create(ClientDtoRequest request) {
        Session session = sessionFactory.getCurrentSession();
        String hql = "INSERT INTO Client (firstName, lastName, " +
                "location, nickInstagram, phone) " +
                "VALUES (:firstName, :lastName, " +
                ":location, :nickInstagram, :phone)";
        MutationQuery mutQuery = session.createMutationQuery(hql);
        mutQuery.setParameter("firstName", request.firstName());
        mutQuery.setParameter("lastName", request.lastName());
        mutQuery.setParameter("location", request.location());
        mutQuery.setParameter("nickInstagram", request.nickInstagram());
        mutQuery.setParameter("phone", request.phone());
        return mutQuery.executeUpdate() > 0;
    }

    @Override
    public Optional<List<Client>> fetchAll() {
        try {
            Session session = sessionFactory.getCurrentSession();
            List<Client> clientList =
                    session.createQuery("FROM Client", Client.class).list();
            return Optional.of(clientList);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<Client> fetchById(Long id) {
        Optional<Client> optional;
        try {
            Session session = sessionFactory.getCurrentSession();
            Query<Client> query = session.createQuery(
                    "FROM Client c WHERE c.id = :id", Client.class);
            query.setParameter("id", id);
            optional = query.uniqueResultOptional();
            return optional;
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public boolean update(Long id, ClientDtoRequest request) {
        try {
            Session session = sessionFactory.getCurrentSession();
            String hql = "UPDATE Client SET firstName = :firstName, " +
                    "lastName = :lastName, location = :location, " +
                    "nickInstagram = :nickInstagram, phone = :phone " +
                    "WHERE id = :id";
            MutationQuery mutQuery = session.createMutationQuery(hql);
            mutQuery.setParameter("firstName", request.firstName());
            mutQuery.setParameter("lastName", request.lastName());
            mutQuery.setParameter("location", request.location());
            mutQuery.setParameter("nickInstagram", request.nickInstagram());
            mutQuery.setParameter("phone", request.phone());
            mutQuery.setParameter("id", id);
            mutQuery.executeUpdate();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean delete(Long id) {
        try {
            Session session = sessionFactory.getCurrentSession();
            Client client = session.byId(Client.class).load(id);
            session.remove(client);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
