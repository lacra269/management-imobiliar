package ro.managementimobiliar.proprietati.domain.strategy;

/**
 * STRATEGY PATTERN - Interface
 * Definește contractul pentru calculul chiriei
 */
public interface IStrategieCalculChirie {
    /**
     * Calculează chiria pe baza prețului de bază
     * @param pretBaza Prețul de bază al chiriei
     * @return Chiria calculată conform strategiei
     */
    double calculeaza(double pretBaza);

    /**
     * Returnează numele strategiei (pentru logging/debug)
     */
    String getNume();
}
