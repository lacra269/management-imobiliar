package ro.managementimobiliar.financiar.domain.rapoarte;

/**
 * FACTORY METHOD PATTERN - Product Interface
 * Interfața pentru toate rapoartele
 */
public interface IRaport {
    String getTitlu();
    String getContinut();
    String toJson();
    String toCsv();
    String toPdf();
}