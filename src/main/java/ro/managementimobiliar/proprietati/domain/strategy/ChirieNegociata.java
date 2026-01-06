package ro.managementimobiliar.proprietati.domain.strategy;

/**
 * STRATEGY PATTERN - Concrete Strategy 4
 * Chirie negociată - preț fix negociat cu clientul
 */
public class ChirieNegociata implements IStrategieCalculChirie {
    private final double pretNegociat;

    /**
     * @param pretNegociat Prețul negociat final
     */
    public ChirieNegociata(double pretNegociat) {
        this.pretNegociat = pretNegociat;
    }

    @Override
    public double calculeaza(double pretBaza) {
        return pretNegociat; // Ignoră prețul de bază, folosește prețul negociat
    }

    @Override
    public String getNume() {
        return "Chirie Negociată (" + pretNegociat + " EUR)";
    }
}