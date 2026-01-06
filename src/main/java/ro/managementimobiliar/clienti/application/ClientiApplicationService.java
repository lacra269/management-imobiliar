package ro.managementimobiliar.clienti.application;

import ro.managementimobiliar.clienti.domain.entities.Client;
import ro.managementimobiliar.clienti.domain.repositories.ClientRepo;
import ro.managementimobiliar.clienti.domain.valueobjects.Email;
import ro.managementimobiliar.clienti.domain.valueobjects.Telefon;
import ro.managementimobiliar.common.enums.TipClient;
import ro.managementimobiliar.common.types.Adresa;
import ro.managementimobiliar.common.types.IdClient;

public class ClientiApplicationService {

    private final ClientRepo clientRepo;

    public ClientiApplicationService(ClientRepo clientRepo) {
        this.clientRepo = clientRepo;
    }

    public IdClient adaugaClient(String nume,
                                 String cnp,
                                 String emailStr,
                                 String telefonStr,
                                 Adresa adresa,
                                 TipClient tipClient) {

        Email email = new Email(emailStr);
        Telefon telefon = new Telefon(telefonStr);

        IdClient idClient = IdClient.genereaza();

        Client client = new Client(
                idClient,
                nume,
                cnp,
                email,
                telefon,
                adresa,
                tipClient
        );

        clientRepo.add(client);
        return idClient;
    }

    public void actualizareClient(IdClient idClient,
                                  String numeNou,
                                  String emailNou,
                                  String telefonNou) {

        Client client = clientRepo.findById(idClient);

        if (numeNou != null) {
            client.setNume(numeNou);
        }
        if (emailNou != null) {
            client.setEmail(new Email(emailNou));
        }
        if (telefonNou != null) {
            client.setTelefon(new Telefon(telefonNou));
        }

        clientRepo.update(client);
    }

    public void dezactiveazaClient(IdClient idClient) {
        Client client = clientRepo.findById(idClient);
        client.dezactiveaza();
        clientRepo.update(client);
    }
}
