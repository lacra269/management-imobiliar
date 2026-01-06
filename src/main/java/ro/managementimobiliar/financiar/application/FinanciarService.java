package ro.managementimobiliar.financiar.application;

import ro.managementimobiliar.common.types.*;
import ro.managementimobiliar.common.enums.*;
import ro.managementimobiliar.financiar.domain.entities.*;
import ro.managementimobiliar.financiar.domain.repositories.*;
import ro.managementimobiliar.financiar.domain.payment.IProcesorPlata;
import ro.managementimobiliar.financiar.infrastructure.adapters.*;
import java.time.LocalDate;
import java.util.*;

/**
 * ⭐ Application Service care FOLOSEȘTE ADAPTER PATTERN
 * Pattern-ul E INTEGRAT în logica business, NU demonstrat standalone
 */
public class FinanciarService {

    private final FacturaRepo facturaRepo;
    private final PlataRepo plataRepo;
    private final Map<MetodaPlata, IProcesorPlata> procesoare;

    public FinanciarService(FacturaRepo facturaRepo, PlataRepo plataRepo) {
        this.facturaRepo = facturaRepo;
        this.plataRepo = plataRepo;

        // ⭐ ADAPTER PATTERN - Inițializare procesoare
        this.procesoare = new HashMap<>();
        procesoare.put(MetodaPlata.CARD, new StripeAdapter());
        procesoare.put(MetodaPlata.PAYPAL, new PayPalAdapter());
        procesoare.put(MetodaPlata.TRANSFER_BANCAR, new TransferBancarAdapter());
    }

    /**
     * USE CASE: Generare factură
     */
    public Factura genereazaFactura(IdContract idContract, double suma,
                                    LocalDate dataEmitere, LocalDate dataScadenta) {
        IdFactura idFactura = IdFactura.genereaza();
        Factura factura = new Factura(idFactura, idContract, suma, dataEmitere, dataScadenta);
        return facturaRepo.save(factura);
    }

    /**
     * ⭐ USE CASE: Procesare Plată prin Adapter
     * ADAPTER PATTERN - Interfață uniformă pentru API-uri diferite
     */
    public Plata proceseazaPlata(IdFactura idFactura,
                                 MetodaPlata metodaPlata,
                                 Map<String, String> detalii) {
        // 1. Validare factură
        Factura factura = facturaRepo.findById(idFactura)
                .orElseThrow(() -> new RuntimeException("Factura nu există"));

        if (factura.getStatus() != StatusFactura.EMISA) {
            throw new RuntimeException("Factura nu poate fi plătită");
        }

        // 2. ⭐ ADAPTER PATTERN - Selectare procesor
        IProcesorPlata procesor = procesoare.get(metodaPlata);
        if (procesor == null) {
            throw new RuntimeException("Metodă de plată nesuportată");
        }

        // 3. ⭐ ADAPTER PATTERN - Apel uniform indiferent de API
        boolean succes = procesor.proceseazaPlata(
                factura.getSuma(),
                detalii.getOrDefault("currency", "EUR"),
                detalii
        );

        if (!succes) {
            throw new RuntimeException("Procesarea plății a eșuat");
        }

        // 4. Creare plată & actualizare factură
        IdPlata idPlata = IdPlata.genereaza();
        Plata plata = new Plata(idPlata, idFactura, factura.getSuma(),
                LocalDate.now(), metodaPlata);

        factura.setStatus(StatusFactura.PLATITA);
        facturaRepo.save(factura);

        return plataRepo.save(plata);
    }
}
