package ro.managementimobiliar.financiar.domain.rapoarte;

import java.time.LocalDate;

/**
 * FACTORY METHOD PATTERN - Abstract Creator
 * Definește Template Method + Factory Method
 */
public abstract class GeneratorRaport {

    /**
     * TEMPLATE METHOD - Procesul fix de generare raport
     * 1. Colectează date
     * 2. Procesează date
     * 3. Creează raport (FACTORY METHOD)
     */
    public final IRaport genereaza(LocalDate dataStart, LocalDate dataEnd) {
        System.out.println("  → Colectare date pentru " + getTipRaport() + "...");
        var date = colecteazaDate(dataStart, dataEnd);

        System.out.println("  → Procesare date...");
        var dateProcesate = proceseazaDate(date);

        System.out.println("  → Creare raport...");
        return creeazaRaport(dataStart, dataEnd, dateProcesate);
    }

    /**
     * Hook method - poate fi suprascris de subclase
     */
    protected Object colecteazaDate(LocalDate dataStart, LocalDate dataEnd) {
        return null; // Default implementation
    }

    /**
     * Hook method - poate fi suprascris de subclase
     */
    protected Object proceseazaDate(Object date) {
        return date; // Default implementation
    }

    /**
     * FACTORY METHOD - Fiecare subclasă implementează crearea specifică
     */
    protected abstract IRaport creeazaRaport(LocalDate dataStart, LocalDate dataEnd, Object date);

    /**
     * Hook method pentru tip raport (logging)
     */
    protected abstract String getTipRaport();
}