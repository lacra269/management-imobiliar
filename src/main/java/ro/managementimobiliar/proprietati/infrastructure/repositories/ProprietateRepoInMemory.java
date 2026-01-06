package ro.managementimobiliar.proprietati.infrastructure.repositories;

import ro.managementimobiliar.common.types.IdProprietate;
import ro.managementimobiliar.proprietati.domain.entities.Proprietate;
import ro.managementimobiliar.proprietati.domain.repositories.ProprietateRepo;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ProprietateRepoInMemory implements ProprietateRepo {

    private final Map<String, Proprietate> storage = new ConcurrentHashMap<>();

    // ✅ CORESPUNDE interfeței
    @Override
    public void save(Proprietate proprietate) {
        storage.put(proprietate.getIdProprietate().value(), proprietate);
        System.out.println("✓ Proprietate salvată: " + proprietate.getAdresa());
    }

    // ✅ Optional
    @Override
    public Optional<Proprietate> findById(IdProprietate id) {
        return Optional.ofNullable(storage.get(id.value()));
    }

    @Override
    public List<Proprietate> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(IdProprietate id) {
        Proprietate removed = storage.remove(id.value());
        if (removed == null) {
            throw new IllegalArgumentException(
                    "Nu există proprietate cu ID-ul: " + id.value()
            );
        }
        System.out.println("✓ Proprietate ștearsă: " + id.value());
    }
}
