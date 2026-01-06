package ro.managementimobiliar.financiar.application.rapoarte;

import ro.managementimobiliar.common.enums.TipRaport;
import ro.managementimobiliar.financiar.domain.rapoarte.*;
import ro.managementimobiliar.financiar.domain.repositories.*;
import ro.managementimobiliar.proprietati.domain.repositories.*;
import java.time.LocalDate;
import java.util.*;

/**
 * ⭐ Application Service care FOLOSEȘTE FACTORY METHOD PATTERN
 * Pattern-ul E INTEGRAT în logica business, NU demonstrat standalone
 */
public class RapoarteService {

    private final Map<TipRaport, GeneratorRaport> generatoare;

    public RapoarteService(FacturaRepo facturaRepo, PlataRepo plataRepo,
                           ProprietateRepo proprietateRepo, ContractRepo contractRepo) {

        // ⭐ FACTORY METHOD - Înregistrare creators
        this.generatoare = new HashMap<>();
        generatoare.put(TipRaport.FINANCIAR,
                new GeneratorRaportFinanciar(facturaRepo, plataRepo));
        generatoare.put(TipRaport.OCUPARE,
                new GeneratorRaportOcupare(proprietateRepo, contractRepo));
    }

    /**
     * ⭐ USE CASE: Generare Raport
     * FACTORY METHOD PATTERN - Delegare către creator
     */
    public IRaport genereazaRaport(TipRaport tipRaport, LocalDate dataStart, LocalDate dataEnd) {
        GeneratorRaport generator = generatoare.get(tipRaport);
        if (generator == null) {
            throw new RuntimeException("Tip raport nesuportat: " + tipRaport);
        }

        // ⭐ FACTORY METHOD în acțiune
        return generator.genereaza(dataStart, dataEnd);
    }
}