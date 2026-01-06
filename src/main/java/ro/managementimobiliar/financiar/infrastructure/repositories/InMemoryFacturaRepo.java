package ro.managementimobiliar.financiar.infrastructure.repositories;

import ro.managementimobiliar.common.types.IdFactura;
import ro.managementimobiliar.financiar.domain.entities.Factura;
import ro.managementimobiliar.financiar.domain.repositories.FacturaRepo;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryFacturaRepo implements FacturaRepo {
    private final Map<IdFactura, Factura> storage = new ConcurrentHashMap<>();

    @Override
    public Factura save(Factura factura) {
        storage.put(factura.getIdFactura(), factura);
        return factura;
    }

    @Override
    public Optional<Factura> findById(IdFactura id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Factura> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public void deleteById(IdFactura id) {
        storage.remove(id);
    }
}
