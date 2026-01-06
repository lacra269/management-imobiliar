package ro.managementimobiliar.proprietati.infrastructure.repositories;

import ro.managementimobiliar.common.types.IdProprietate;
import ro.managementimobiliar.proprietati.domain.entities.Proprietate;
import ro.managementimobiliar.proprietati.domain.repositories.ProprietateRepo;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryProprietateRepo implements ProprietateRepo {

    private final Map<IdProprietate, Proprietate> storage =
            new ConcurrentHashMap<>();

    @Override
    public void save(Proprietate proprietate) {
        storage.put(proprietate.getIdProprietate(), proprietate);
        System.out.println("✓ Proprietate salvată: " + proprietate.getIdProprietate());
    }

    @Override
    public Optional<Proprietate> findById(IdProprietate id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Proprietate> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(IdProprietate id) {
        storage.remove(id);
        System.out.println("✓ Proprietate ștearsă: " + id);
    }
}
