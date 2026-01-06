package ro.managementimobiliar.clienti.domain.valueobjects;

import java.util.Objects;

public class Telefon {
    private final String numar;

    public Telefon(String numar) {
        if (numar == null || !numar.matches("^\\+?[0-9]{10,15}$")) {
            throw new IllegalArgumentException("Numar de telefon invalid");
        }
        this.numar = numar;
    }

    public String getNumar() {
        return numar;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Telefon)) return false;
        Telefon telefon = (Telefon) o;
        return Objects.equals(numar, telefon.numar);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numar);
    }

    @Override
    public String toString() {
        return numar;
    }
}
