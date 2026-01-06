package ro.managementimobiliar.financiar.application.rapoarte;

import ro.managementimobiliar.financiar.domain.rapoarte.*;
import ro.managementimobiliar.proprietati.domain.repositories.*;
import ro.managementimobiliar.proprietati.domain.entities.Proprietate;
import ro.managementimobiliar.common.enums.StatusProprietate;
import java.time.LocalDate;

/**
 * ⭐ FACTORY METHOD PATTERN - Concrete Creator 2
 */
public class GeneratorRaportOcupare extends GeneratorRaport {

    private final ProprietateRepo proprietateRepo;
    private final ContractRepo contractRepo;

    public GeneratorRaportOcupare(ProprietateRepo proprietateRepo, ContractRepo contractRepo) {
        this.proprietateRepo = proprietateRepo;
        this.contractRepo = contractRepo;
    }

    @Override
    protected Object colecteazaDate(LocalDate dataStart, LocalDate dataEnd) {
        return proprietateRepo.findAll();
    }

    @Override
    protected Object proceseazaDate(Object date) {
        var proprietati = (java.util.List<Proprietate>) date;
        int total = proprietati.size();
        int inchiriate = (int) proprietati.stream()
                .filter(p -> p.getStatus() == StatusProprietate.INCHIRIATA)
                .count();
        return new Object[] { total, inchiriate };
    }

    @Override
    protected IRaport creeazaRaport(LocalDate dataStart, LocalDate dataEnd, Object date) {
        var processed = (Object[]) date;
        int total = (int) processed[0];
        int inchiriate = (int) processed[1];

        return new RaportOcupare(dataStart, dataEnd, total, inchiriate);
    }

    @Override
    protected String getTipRaport() {
        return "OCUPARE";
    }
}