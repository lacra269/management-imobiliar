package ro.managementimobiliar.common.types;

public record Adresa(
        String strada,
        String numar,
        String oras,
        String codPostal,
        String tara
) {
    @Override
    public String toString() {
        return strada + " " + numar + ", " + oras + " " + codPostal + ", " + tara;
    }
}
