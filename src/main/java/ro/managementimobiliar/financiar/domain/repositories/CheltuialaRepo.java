// CheltuialaRepo.java
// Locație: ro.managementimobiliar.financiar.domain.repositories
package ro.managementimobiliar.financiar.domain.repositories;

import ro.managementimobiliar.common.types.Perioada;
import ro.managementimobiliar.financiar.domain.entities.Cheltuiala;
import java.util.List;

public interface CheltuialaRepo {
    void add(Cheltuiala cheltuiala);
    List<Cheltuiala> findByPerioada(Perioada perioada);
}