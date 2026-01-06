package ro.managementimobiliar.proprietati.domain.repositories;

import ro.managementimobiliar.common.types.IdContract;
import ro.managementimobiliar.proprietati.domain.entities.ContractInchiriere;
import java.util.*;

public interface ContractRepo {
    ContractInchiriere save(ContractInchiriere contract);
    Optional<ContractInchiriere> findById(IdContract id);
    List<ContractInchiriere> findAll();
    void deleteById(IdContract id);
}