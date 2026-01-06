package ro.managementimobiliar.financiar.domain.repositories;

import ro.managementimobiliar.common.types.*;
import ro.managementimobiliar.financiar.domain.entities.Plata;
import java.util.*;

public interface PlataRepo {
    Plata save(Plata plata);
    Optional<Plata> findById(IdPlata id);
    List<Plata> findAll();
    void deleteById(IdPlata id);
    Optional<Plata> findByIdFactura(IdFactura idFactura);
}