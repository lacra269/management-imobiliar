package ro.managementimobiliar.clienti.infrastructure.repositories;

import ro.managementimobiliar.clienti.domain.entities.Client;
import ro.managementimobiliar.clienti.domain.repositories.ClientRepo;
import ro.managementimobiliar.common.types.IdClient;

import java.util.*;

public class InMemoryClientRepo implements ClientRepo {

    private final Map<IdClient, Client> storage = new HashMap<>();

    @Override
    public void add(Client client) {
        if (client == null) throw new IllegalArgumentException("Clientul nu poate fi null");
        storage.put(client.getId(), client);
    }

    @Override
    public Client findById(IdClient idClient) {
        Client client = storage.get(idClient);
        if (client == null) throw new IllegalArgumentException("Clientul nu a fost găsit");
        return client;
    }

    @Override
    public void update(Client client) {
        if (client == null) throw new IllegalArgumentException("Clientul nu poate fi null");
        if (!storage.containsKey(client.getId()))
            throw new IllegalArgumentException("Clientul nu există în repository");
        storage.put(client.getId(), client);
    }

    @Override
    public List<Client> findAll() {
        return new ArrayList<>(storage.values());
    }
}
