package ro.managementimobiliar.proprietati.domain.strategy;

/**
 * STRATEGY PATTERN - Concrete Strategy 3
 * Chirie progresivă - indexată la inflație
 */
public class ChirieProgresiva implements IStrategieCalculChirie {
    private final double rataInflatie;

    /**
     * @param rataInflatie Rata inflației anuale (ex: 0.05 = 5%)
     */
    public ChirieProgresiva(double rataInflatie) {
        this.rataInflatie = rataInflatie;
    }

    @Override
    public double calculeaza(double pretBaza) {
        return pretBaza * (1 + rataInflatie);
    }

    @Override
    public String getNume() {
        return "Chirie Progresivă (inflație " + (rataInflatie * 100) + "%)";
    }
}