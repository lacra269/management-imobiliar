package ro.managementimobiliar.financiar.infrastructure.repositories;

import ro.managementimobiliar.common.types.*;
import ro.managementimobiliar.financiar.domain.entities.Plata;
import ro.managementimobiliar.financiar.domain.repositories.PlataRepo;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryPlataRepo implements PlataRepo {
    private final Map<IdPlata, Plata> storage = new ConcurrentHashMap<>();

    @Override
    public Plata save(Plata plata) {
        storage.put(plata.getIdPlata(), plata);
        return plata;
    }

    @Override
    public Optional<Plata> findById(IdPlata id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Plata> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(IdPlata id) {
        storage.remove(id);
    }

    @Override
    public Optional<Plata> findByIdFactura(IdFactura idFactura) {
        return storage.values().stream()
                .filter(p -> p.getIdFactura().equals(idFactura))
                .findFirst();
    }
}