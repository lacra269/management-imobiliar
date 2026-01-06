package ro.managementimobiliar.clienti.domain.repositories;

import ro.managementimobiliar.clienti.domain.entities.Client;
import ro.managementimobiliar.common.types.IdClient;

import java.util.List;

public interface ClientRepo {

    void add(Client client);

    Client findById(IdClient idClient);

    void update(Client client);

    // ✅ Adăugat findAll pentru Main.java
    List<Client> findAll();
}
