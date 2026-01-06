package ro.managementimobiliar.financiar.domain.payment;

public class DetaliiPlata {
    private Double suma;
    private String descriere;
    private String tokenCard;
    private String emailPlata;
    private String ibanSursa;
    private String ibanDestinatie;

    public DetaliiPlata(Double suma, String descriere) {
        this.suma = suma;
        this.descriere = descriere;
    }

    // Getters și Setters
    public Double getSuma() { return suma; }
    public String getDescriere() { return descriere; }
    public String getTokenCard() { return tokenCard; }
    public void setTokenCard(String tokenCard) { this.tokenCard = tokenCard; }
    public String getEmailPlata() { return emailPlata; }
    public void setEmailPlata(String emailPlata) { this.emailPlata = emailPlata; }
    public String getIbanSursa() { return ibanSursa; }
    public void setIbanSursa(String ibanSursa) { this.ibanSursa = ibanSursa; }
    public String getIbanDestinatie() { return ibanDestinatie; }
    public void setIbanDestinatie(String ibanDestinatie) { this.ibanDestinatie = ibanDestinatie; }
}