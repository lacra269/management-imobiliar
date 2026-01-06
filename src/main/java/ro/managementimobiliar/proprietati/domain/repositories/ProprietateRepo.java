package ro.managementimobiliar.proprietati.domain.repositories;

import ro.managementimobiliar.common.types.IdProprietate;
import ro.managementimobiliar.proprietati.domain.entities.Proprietate;

import java.util.List;
import java.util.Optional;

public interface ProprietateRepo {

    void save(Proprietate proprietate);

    Optional<Proprietate> findById(IdProprietate id);

    List<Proprietate> findAll();

    void deleteById(IdProprietate id);
}
