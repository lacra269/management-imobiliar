package ro.managementimobiliar.financiar.domain.valueobjects;

public class ValoareFactura {
    private final Double valoareFaraTVA;
    private final Double valoareTVA;
    private final Double valoareTotala;
    private static final Double COTA_TVA = 0.19;

    public ValoareFactura(Double valoareFaraTVA) {
        if (valoareFaraTVA == null || valoareFaraTVA < 0) {
            throw new IllegalArgumentException("Valoarea nu poate fi negativa");
        }
        this.valoareFaraTVA = valoareFaraTVA;
        this.valoareTVA = valoareFaraTVA * COTA_TVA;
        this.valoareTotala = valoareFaraTVA + valoareTVA;
    }

    public Double getValoareFaraTVA() { return valoareFaraTVA; }
    public Double getValoareTVA() { return valoareTVA; }
    public Double getValoareTotala() { return valoareTotala; }

    @Override
    public String toString() {
        return String.format("%.2f EUR (fara TVA: %.2f)", valoareTotala, valoareFaraTVA);
    }
}