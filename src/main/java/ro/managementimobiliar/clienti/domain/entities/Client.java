package ro.managementimobiliar.clienti.domain.entities;

import ro.managementimobiliar.clienti.domain.valueobjects.Email;
import ro.managementimobiliar.clienti.domain.valueobjects.Telefon;
import ro.managementimobiliar.common.enums.TipClient;
import ro.managementimobiliar.common.types.Adresa;
import ro.managementimobiliar.common.types.IdClient;

public class Client {

    private IdClient id;
    private String nume;
    private String cnp;
    private Email email;
    private Telefon telefon;
    private Adresa adresa;
    private TipClient tipClient;
    private boolean activ;

    public Client(IdClient id,
                  String nume,
                  String cnp,
                  Email email,
                  Telefon telefon,
                  Adresa adresa,
                  TipClient tipClient) {

        if (id == null) throw new IllegalArgumentException("Id-ul este obligatoriu");
        if (nume == null || nume.isBlank()) throw new IllegalArgumentException("Numele este obligatoriu");
        if (cnp == null || cnp.isBlank()) throw new IllegalArgumentException("CNP-ul este obligatoriu");
        if (email == null) throw new IllegalArgumentException("Email-ul este obligatoriu");
        if (telefon == null) throw new IllegalArgumentException("Telefonul este obligatoriu");
        if (adresa == null) throw new IllegalArgumentException("Adresa este obligatorie");
        if (tipClient == null) throw new IllegalArgumentException("Tip client obligatoriu");

        this.id = id;
        this.nume = nume;
        this.cnp = cnp;
        this.email = email;
        this.telefon = telefon;
        this.adresa = adresa;
        this.tipClient = tipClient;
        this.activ = true;
    }

    public Client(IdClient idClient, String ionPopescu, String mail, String number, TipClient tipClient) {
    }

    // 🔹 Comportament de domeniu

    public void dezactiveaza() {
        this.activ = false;
    }

    public void setNume(String nume) {
        if (nume == null || nume.isBlank())
            throw new IllegalArgumentException("Numele nu poate fi gol");
        this.nume = nume;
    }

    public void setEmail(Email email) {
        if (email == null)
            throw new IllegalArgumentException("Email invalid");
        this.email = email;
    }

    public void setTelefon(Telefon telefon) {
        if (telefon == null)
            throw new IllegalArgumentException("Telefon invalid");
        this.telefon = telefon;
    }

    // 🔹 Getteri

    public IdClient getId() {
        return id;
    }

    public String getNume() {
        return nume;
    }

    public String getCnp() {
        return cnp;
    }

    public Email getEmail() {
        return email;
    }

    public Telefon getTelefon() {
        return telefon;
    }

    public Adresa getAdresa() {
        return adresa;
    }

    public TipClient getTipClient() {
        return tipClient;
    }

    public boolean isActiv() {
        return activ;
    }
}
