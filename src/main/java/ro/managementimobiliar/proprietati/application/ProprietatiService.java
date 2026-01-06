package ro.managementimobiliar.proprietati.application;

import ro.managementimobiliar.common.types.*;
import ro.managementimobiliar.common.enums.*;
import ro.managementimobiliar.proprietati.domain.entities.*;
import ro.managementimobiliar.proprietati.domain.repositories.*;
import ro.managementimobiliar.proprietati.domain.strategy.*;

import java.time.LocalDate;

/**
 * ⭐ Application Service care FOLOSEȘTE STRATEGY PATTERN
 * Pattern-ul este integrat în logica de business (DDD)
 */
public class ProprietatiService {

    private final ProprietateRepo proprietateRepo;
    private final ContractRepo contractRepo;

    public ProprietatiService(ProprietateRepo proprietateRepo,
                              ContractRepo contractRepo) {
        this.proprietateRepo = proprietateRepo;
        this.contractRepo = contractRepo;
    }

    /**
     * ⭐ USE CASE: Creare contract de închiriere
     * Folosește Strategy Pattern pentru calcul chirie
     */
    public ContractInchiriere creeazaContract(IdProprietate idProprietate,
                                              IdClient idClient,
                                              TipChirie tipChirie,
                                              LocalDate dataStart,
                                              int durataLuni) {

        // 1. Validare proprietate
        Proprietate proprietate = proprietateRepo.findById(idProprietate)
                .orElseThrow(() ->
                        new RuntimeException("Proprietatea nu există"));

        if (proprietate.getStatus() != StatusProprietate.DISPONIBILA) {
            throw new RuntimeException("Proprietatea nu este disponibilă");
        }

        // 2. Creare contract
        IdContract idContract = IdContract.genereaza();
        Perioada perioada = new Perioada(
                dataStart,
                dataStart.plusMonths(durataLuni)
        );

        ContractInchiriere contract = new ContractInchiriere(
                idContract,
                idProprietate,
                idClient,
                perioada,
                proprietate.getPretChirie()
        );

        // 3. ⭐ Strategy Pattern
        IStrategieCalculChirie strategie = selecteazaStrategie(
                tipChirie,
                proprietate.getPretChirie(),
                durataLuni
        );
        contract.setStrategieCalculChirie(strategie);

        // 4. Actualizare status proprietate
        proprietate.setStatus(StatusProprietate.INCHIRIATA);

        // 5. Persistență
        contractRepo.save(contract);
        proprietateRepo.save(proprietate);

        return contract;
    }

    /**
     * ⭐ Strategy Pattern – selectare strategie bazată pe business logic
     */
    private IStrategieCalculChirie selecteazaStrategie(TipChirie tipChirie,
                                                       double pretBaza,
                                                       int durataLuni) {

        return switch (tipChirie) {
            case FIXA -> new ChirieFixa();

            case SEZONIERA -> {
                int luna = LocalDate.now().getMonthValue();
                boolean sezonInalt = luna >= 6 && luna <= 8;
                yield new ChirieSezoniera(sezonInalt ? 1.2 : 0.9);
            }

            case PROGRESIVA ->
                    new ChirieProgresiva(0.05); // 5% inflație

            case NEGOCIATA -> {
                double discount = durataLuni >= 12 ? 0.15 : 0.10;
                yield new ChirieNegociata(
                        pretBaza * (1 - discount)
                );
            }
        };
    }

    /**
     * USE CASE: Calcul chirie lunară
     */
    public double calculeazaChirieLunara(IdContract idContract) {

        ContractInchiriere contract = contractRepo.findById(idContract)
                .orElseThrow(() ->
                        new RuntimeException("Contractul nu există"));

        return contract.calculeazaChirie();
    }

    /**
     * USE CASE: Adăugare proprietate nouă
     */
    public Proprietate adaugaProprietate(Adresa adresa,
                                         TipProprietate tip,
                                         double suprafata,
                                         double pretChirie) {

        IdProprietate id = IdProprietate.genereaza();


        Proprietate proprietate = new Proprietate(
                id,
                adresa,
                tip,
                suprafata,
                pretChirie
        );

        proprietateRepo.save(proprietate); // persistă
        return proprietate;                // returnează entitatea
    }
}
