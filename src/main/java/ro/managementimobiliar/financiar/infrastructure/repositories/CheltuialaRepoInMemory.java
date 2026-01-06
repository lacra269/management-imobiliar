// CheltuialaRepoInMemory.java
// Locație: ro.managementimobiliar.financiar.infrastructure.repositories
package ro.managementimobiliar.financiar.infrastructure.repositories;

import ro.managementimobiliar.common.types.Perioada;
import ro.managementimobiliar.financiar.domain.entities.Cheltuiala;
import ro.managementimobiliar.financiar.domain.repositories.CheltuialaRepo;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class CheltuialaRepoInMemory implements CheltuialaRepo {
    private Map<String, Cheltuiala> storage = new ConcurrentHashMap<>();

    @Override
    public void add(Cheltuiala cheltuiala) {
        storage.put(cheltuiala.getIdCheltuiala(), cheltuiala);
        System.out.println("✓ Cheltuială adăugată: " + cheltuiala.getTipCheltuiala());
    }

    @Override
    public List<Cheltuiala> findByPerioada(Perioada perioada) {
        return storage.values().stream()
                .filter(c -> perioada.contine(c.getData()))
                .collect(Collectors.toList());
    }
}