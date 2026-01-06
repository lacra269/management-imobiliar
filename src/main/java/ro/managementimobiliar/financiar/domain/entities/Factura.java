package ro.managementimobiliar.financiar.domain.entities;

import lombok.Data;
import ro.managementimobiliar.common.types.*;
import ro.managementimobiliar.common.enums.StatusFactura;
import java.time.LocalDate;

@Data
public class Factura {
    private IdFactura idFactura;
    private IdContract idContract;
    private double suma;
    private LocalDate dataEmitere;
    private LocalDate dataScadenta;
    private StatusFactura status;

    public Factura(IdFactura idFactura, IdContract idContract, double suma,
                   LocalDate dataEmitere, LocalDate dataScadenta) {
        this.idFactura = idFactura;
        this.idContract = idContract;
        this.suma = suma;
        this.dataEmitere = dataEmitere;
        this.dataScadenta = dataScadenta;
        this.status = StatusFactura.EMISA;
    }
}