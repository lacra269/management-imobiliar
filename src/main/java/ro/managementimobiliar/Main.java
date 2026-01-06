package ro.managementimobiliar;

import ro.managementimobiliar.common.types.*;
import ro.managementimobiliar.common.enums.*;
import ro.managementimobiliar.clienti.domain.entities.Client;
import ro.managementimobiliar.clienti.domain.repositories.ClientRepo;
import ro.managementimobiliar.clienti.infrastructure.repositories.InMemoryClientRepo;
import ro.managementimobiliar.proprietati.domain.entities.*;
import ro.managementimobiliar.proprietati.domain.repositories.*;
import ro.managementimobiliar.proprietati.infrastructure.repositories.*;
import ro.managementimobiliar.proprietati.application.ProprietatiService;
import ro.managementimobiliar.financiar.domain.entities.*;
import ro.managementimobiliar.financiar.domain.repositories.*;
import ro.managementimobiliar.financiar.infrastructure.repositories.*;
import ro.managementimobiliar.financiar.application.FinanciarService;
import ro.managementimobiliar.financiar.application.rapoarte.RapoarteService;
import ro.managementimobiliar.financiar.domain.rapoarte.IRaport;

import java.time.LocalDate;
import java.util.*;

/**
 * ⚠️ IMPORTANT: Main.java NU CONȚINE Design Patterns!
 *
 * Design Patterns-urile sunt INTEGRATE în:
 *   ✅ ProprietatiService (STRATEGY)
 *   ✅ FinanciarService (ADAPTER)
 *   ✅ RapoarteService (FACTORY METHOD)
 *
 * Main doar:
 *   - Inițializează repositories
 *   - Creează servicii
 *   - Apelează USE CASES
 *   - Afișează rezultate
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("""
         
              SISTEM MANAGEMENT IMOBILIAR - DESIGN PATTERNS INTEGRATE    
                   Bordeanu Lăcrămioara, Negru Ionela, Paulet Ioana      
           
            """);

        // ============ SETUP: Repositories ============
        ProprietateRepo proprietateRepo = new ProprietateRepoInMemory();

        ContractRepo contractRepo = new InMemoryContractRepo();
        ClientRepo clientRepo = new InMemoryClientRepo();
        FacturaRepo facturaRepo = new InMemoryFacturaRepo();
        PlataRepo plataRepo = new InMemoryPlataRepo();

        // ============ SETUP: Services (conțin patterns!) ============
        ProprietatiService proprietatiService = new ProprietatiService(
                proprietateRepo, contractRepo
        );

        FinanciarService financiarService = new FinanciarService(
                facturaRepo, plataRepo
        );

        RapoarteService rapoarteService = new RapoarteService(
                facturaRepo, plataRepo, proprietateRepo, contractRepo
        );

        // ============ SETUP: Date Inițiale ============
        setupDateInitiale(proprietatiService, clientRepo);

        // ============ DEMO 1: STRATEGY PATTERN ============
        System.out.println("\n" + "═".repeat(70));
        System.out.println(" DEMO 1: STRATEGY PATTERN în ProprietatiService");
        System.out.println("═".repeat(70));
        System.out.println("""
            
             Pattern-ul se află în: ProprietatiService.creeazaContract()
               Main doar APELEAZĂ serviciul, NU implementează pattern-ul!
            """);

        demoStrategyPattern(proprietatiService, clientRepo, proprietateRepo);


        // ============ DEMO 2: ADAPTER PATTERN ============
        System.out.println("\n" + "═".repeat(70));
        System.out.println(" DEMO 2: ADAPTER PATTERN în FinanciarService");
        System.out.println("═".repeat(70));
        System.out.println("""
            
             Pattern-ul se află în: FinanciarService.proceseazaPlata()
               Main doar APELEAZĂ serviciul, NU implementează pattern-ul!
            """);

        demoAdapterPattern(financiarService, contractRepo);

        // ============ DEMO 3: FACTORY METHOD PATTERN ============
        System.out.println("\n" + "═".repeat(70));
        System.out.println(" DEMO 3: FACTORY METHOD PATTERN în RapoarteService");
        System.out.println("═".repeat(70));
        System.out.println("""
            
             Pattern-ul se află în: RapoarteService.genereazaRaport()
               Main doar APELEAZĂ serviciul, NU implementează pattern-ul!
            """);

        demoFactoryMethodPattern(rapoarteService);


    }

    /**
     * DEMO: STRATEGY PATTERN
     * Apelăm serviciul care folosește pattern-ul
     */
    private static void demoStrategyPattern(ProprietatiService service,
                                            ClientRepo clientRepo,
                                            ProprietateRepo proprietateRepo) {


        System.out.println(" DEMO 1: STRATEGY PATTERN în ProprietatiService");

        //  Luăm ID-urile reale, salvate în repository
        List<Proprietate> proprietati = proprietateRepo.findAll();
        List<Client> clienti = clientRepo.findAll();

        IdProprietate idProp1 = proprietati.get(0).getIdProprietate();
        IdProprietate idProp2 = proprietati.get(1).getIdProprietate();
        IdClient idClient = clienti.get(0).getId(); //  CORECT

        System.out.println(" USE CASE 1: Contract cu CHIRIE FIXĂ");

        ContractInchiriere contract1 = service.creeazaContract(
                idProp1,
                idClient,
                TipChirie.FIXA,
                LocalDate.now(),
                12
        );

        double chirie1 = service.calculeazaChirieLunara(contract1.getIdContract());

        System.out.println(" ✓ Contract creat");
        System.out.println("  Chirie FIXĂ: " + chirie1 + " EUR\n");

        System.out.println(" USE CASE 2: Contract cu CHIRIE SEZONIERĂ");

        ContractInchiriere contract2 = service.creeazaContract(
                idProp2,
                idClient,
                TipChirie.SEZONIERA,
                LocalDate.now(),
                6
        );

        double chirie2 = service.calculeazaChirieLunara(contract2.getIdContract());

        System.out.println(" ✓ Contract creat");
        System.out.println("  Chirie SEZONIERĂ: " + chirie2 + " EUR\n");
    }

    /**
     * DEMO: ADAPTER PATTERN
     * Apelăm serviciul care folosește pattern-ul
     */
    private static void demoAdapterPattern(FinanciarService service, ContractRepo contractRepo) {
        IdContract idContract = contractRepo.findAll().get(0).getIdContract();

        System.out.println("📝 USE CASE 1: Plată prin CARD (Stripe Adapter)");
        Factura factura1 = service.genereazaFactura(
                idContract, 500.0, LocalDate.now(), LocalDate.now().plusDays(30)
        );
        System.out.println("   ✓ Factură generată: " + factura1.getIdFactura().value().substring(0, 8) + "...");

        Map<String, String> detaliiCard = Map.of(
                "currency", "EUR",
                "cardNumber", "4242424242424242",
                "cvv", "123"
        );
        Plata plata1 = service.proceseazaPlata(
                factura1.getIdFactura(), MetodaPlata.CARD, detaliiCard
        );
        System.out.println("   ✓ Plată procesată prin Stripe: " + plata1.getIdPlata().value().substring(0, 8) + "...\n");

        System.out.println("USE CASE 2: Plată prin PAYPAL (PayPal Adapter)");
        Factura factura2 = service.genereazaFactura(
                idContract, 600.0, LocalDate.now(), LocalDate.now().plusDays(30)
        );
        System.out.println("   ✓ Factură generată: " + factura2.getIdFactura().value().substring(0, 8) + "...");

        Map<String, String> detaliiPayPal = Map.of(
                "currency", "EUR",
                "email", "client@example.com"
        );
        Plata plata2 = service.proceseazaPlata(
                factura2.getIdFactura(), MetodaPlata.PAYPAL, detaliiPayPal
        );
        System.out.println("   ✓ Plată procesată prin PayPal: " + plata2.getIdPlata().value().substring(0, 8) + "...");
        System.out.println("    Interfață uniformă pentru API-uri diferite!\n");
    }

    /**
     * DEMO: FACTORY METHOD PATTERN
     * Apelăm serviciul care folosește pattern-ul
     */
    private static void demoFactoryMethodPattern(RapoarteService service) {
        LocalDate dataStart = LocalDate.now().minusDays(30);
        LocalDate dataEnd = LocalDate.now();

        System.out.println("USE CASE 1: Raport FINANCIAR (Factory Method)");
        IRaport raportFinanciar = service.genereazaRaport(
                TipRaport.FINANCIAR, dataStart, dataEnd
        );
        System.out.println("   ✓ Raport generat:");
        System.out.println(raportFinanciar.getContinut());

        System.out.println(" USE CASE 2: Raport OCUPARE (Factory Method)");
        IRaport raportOcupare = service.genereazaRaport(
                TipRaport.OCUPARE, dataStart, dataEnd
        );
        System.out.println("   ✓ Raport generat:");
        System.out.println(raportOcupare.getContinut());
        System.out.println("  Template Method (proces) + Factory Method (creare)!\n");
    }

    /**
     * Setup date inițiale pentru demonstrație
     */
    private static void setupDateInitiale(ProprietatiService proprietatiService,
                                          ClientRepo clientRepo) {
        // Proprietăți
        IdProprietate id1 = IdProprietate.of("prop-1");
        Proprietate prop1 = new Proprietate(
                id1,
                new Adresa("Strada Unirii", "10", "București", "010101", "România"),
                TipProprietate.APARTAMENT,
                75.0,
                500.0
        );
        proprietatiService.adaugaProprietate(
                prop1.getAdresa(), prop1.getTipProprietate(),
                prop1.getSuprafata(), prop1.getPretChirie()
        );

        IdProprietate id2 = IdProprietate.of("prop-2");
        Proprietate prop2 = new Proprietate(
                id2,
                new Adresa("Bulevardul Libertății", "25", "Cluj-Napoca", "400123", "România"),
                TipProprietate.APARTAMENT,
                90.0,
                600.0
        );
        proprietatiService.adaugaProprietate(
                prop2.getAdresa(), prop2.getTipProprietate(),
                prop2.getSuprafata(), prop2.getPretChirie()
        );

        IdProprietate id3 = IdProprietate.of("prop-3");
        Proprietate prop3 = new Proprietate(
                id3,
                new Adresa("Strada Victoriei", "5", "Timișoara", "300001", "România"),
                TipProprietate.CASA,
                150.0,
                900.0
        );
        proprietatiService.adaugaProprietate(
                prop3.getAdresa(), prop3.getTipProprietate(),
                prop3.getSuprafata(), prop3.getPretChirie()
        );

        // Client
        IdClient idClient = IdClient.genereaza();
        Client client = new Client(
                idClient,
                "Ion Popescu",
                "ion.popescu@email.com",
                "0741234567",
                TipClient.PERSOANA_FIZICA
        );
        clientRepo.add(client);

    }
}