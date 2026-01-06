package ro.managementimobiliar.proprietati.domain.valueobjects;

import java.util.Objects;

public class Chirie {
    private final Double valoare;
    private final String moneda;

    public Chirie(Double valoare, String moneda) {
        if (valoare == null || valoare <= 0) {
            throw new IllegalArgumentException("Valoarea chiriei trebuie pozitiva");
        }
        this.valoare = valoare;
        this.moneda = moneda != null ? moneda : "EUR";
    }

    public Chirie(Double valoare) {
        this(valoare, "EUR");
    }

    public Double getValoare() {
        return valoare;
    }

    public String getMoneda() {
        return moneda;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Chirie)) return false;
        Chirie chirie = (Chirie) o;
        return Objects.equals(valoare, chirie.valoare) &&
                Objects.equals(moneda, chirie.moneda);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valoare, moneda);
    }

    @Override
    public String toString() {
        return valoare + " " + moneda;
    }
}