package de.darom.jdbc.demo.dao;

import de.darom.jdbc.demo.domain.Client;

import java.util.List;

public interface ClientDao {

    Client getClientById(int clientId);
    ClientOderCount getClientWithTheHighestOderCount();
}
