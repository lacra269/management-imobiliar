package ro.managementimobiliar.financiar.domain.repositories;

import ro.managementimobiliar.common.types.IdFactura;
import ro.managementimobiliar.financiar.domain.entities.Factura;
import java.util.*;

public interface FacturaRepo {
    Factura save(Factura factura);
    Optional<Factura> findById(IdFactura id);
    List<Factura> findAll();
    void deleteById(IdFactura id);
}
