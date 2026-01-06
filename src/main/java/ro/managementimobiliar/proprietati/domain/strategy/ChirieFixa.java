package ro.managementimobiliar.proprietati.domain.strategy;

/**
 * STRATEGY PATTERN - Concrete Strategy 1
 * Chirie fixă - returnează prețul de bază nemodificat
 */
public class ChirieFixa implements IStrategieCalculChirie {

    @Override
    public double calculeaza(double pretBaza) {
        return pretBaza;
    }

    @Override
    public String getNume() {
        return "Chirie Fixă";
    }
}
