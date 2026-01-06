package ro.managementimobiliar.proprietati.infrastructure.repositories;

import ro.managementimobiliar.common.types.IdContract;
import ro.managementimobiliar.proprietati.domain.entities.ContractInchiriere;
import ro.managementimobiliar.proprietati.domain.repositories.ContractRepo;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryContractRepo implements ContractRepo {
    private final Map<IdContract, ContractInchiriere> storage = new ConcurrentHashMap<>();

    @Override
    public ContractInchiriere save(ContractInchiriere contract) {
        storage.put(contract.getIdContract(), contract);
        return contract;
    }

    @Override
    public Optional<ContractInchiriere> findById(IdContract id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<ContractInchiriere> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(IdContract id) {
        storage.remove(id);
    }
}