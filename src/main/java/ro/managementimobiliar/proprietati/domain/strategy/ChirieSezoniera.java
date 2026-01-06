package ro.managementimobiliar.proprietati.domain.strategy;

/**
 * STRATEGY PATTERN - Concrete Strategy 2
 * Chirie sezonieră - variază în funcție de sezon
 */
public class ChirieSezoniera implements IStrategieCalculChirie {
    private final double multiplicatorSezon;

    /**
     * @param multiplicatorSezon 1.2 pentru sezon înalt, 0.9 pentru sezon scăzut
     */
    public ChirieSezoniera(double multiplicatorSezon) {
        this.multiplicatorSezon = multiplicatorSezon;
    }

    @Override
    public double calculeaza(double pretBaza) {
        return pretBaza * multiplicatorSezon;
    }

    @Override
    public String getNume() {
        return "Chirie Sezonieră (x" + multiplicatorSezon + ")";
    }
}