package ro.managementimobiliar.common.enums;

public enum StatusPlata {
    IN_ASTEPTARE("În așteptare"),
    PLATITA("Plătită"),
    ESUATA("Eșuată"),
    RAMBURSAT("Rambursată"),
    NECUNOSCUT("Necunoscut");

    private final String descriere;

    StatusPlata(String descriere) {
        this.descriere = descriere;
    }

    public String getDescriere() {
        return descriere;
    }
}