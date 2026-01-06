package ro.managementimobiliar.financiar.application.rapoarte;

import ro.managementimobiliar.financiar.domain.rapoarte.*;
import ro.managementimobiliar.financiar.domain.repositories.*;
import ro.managementimobiliar.financiar.domain.entities.Factura;
import ro.managementimobiliar.common.enums.StatusFactura;
import java.time.LocalDate;

/**
 * ⭐ FACTORY METHOD PATTERN - Concrete Creator 1
 */
public class GeneratorRaportFinanciar extends GeneratorRaport {

    private final FacturaRepo facturaRepo;
    private final PlataRepo plataRepo;

    public GeneratorRaportFinanciar(FacturaRepo facturaRepo, PlataRepo plataRepo) {
        this.facturaRepo = facturaRepo;
        this.plataRepo = plataRepo;
    }

    @Override
    protected Object colecteazaDate(LocalDate dataStart, LocalDate dataEnd) {
        return facturaRepo.findAll().stream()
                .filter(f -> !f.getDataEmitere().isBefore(dataStart) &&
                        !f.getDataEmitere().isAfter(dataEnd))
                .toList();
    }

    @Override
    protected Object proceseazaDate(Object date) {
        var facturi = (java.util.List<Factura>) date;
        double total = facturi.stream()
                .filter(f -> f.getStatus() == StatusFactura.PLATITA)
                .mapToDouble(Factura::getSuma)
                .sum();
        return new Object[] { total, facturi.size() };
    }

    @Override
    protected IRaport creeazaRaport(LocalDate dataStart, LocalDate dataEnd, Object date) {
        var processed = (Object[]) date;
        double totalVenituri = (double) processed[0];
        int numarFacturi = (int) processed[1];

        return new RaportFinanciar(dataStart, dataEnd, totalVenituri, 0, numarFacturi);
    }

    @Override
    protected String getTipRaport() {
        return "FINANCIAR";
    }
}