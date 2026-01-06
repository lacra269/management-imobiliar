package ro.managementimobiliar.financiar.domain.entities;

import lombok.Data;
import ro.managementimobiliar.common.types.*;
import ro.managementimobiliar.common.enums.MetodaPlata;
import java.time.LocalDate;

@Data
public class Plata {
    private IdPlata idPlata;
    private IdFactura idFactura;
    private double suma;
    private LocalDate data;
    private MetodaPlata metodaPlata;

    public Plata(IdPlata idPlata, IdFactura idFactura, double suma,
                 LocalDate data, MetodaPlata metodaPlata) {
        this.idPlata = idPlata;
        this.idFactura = idFactura;
        this.suma = suma;
        this.data = data;
        this.metodaPlata = metodaPlata;
    }
}
