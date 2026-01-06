package ro.managementimobiliar.financiar.domain.payment;

import java.util.Map;

/**
 * ADAPTER PATTERN - Target Interface
 * Interfața uniformă pentru procesarea plăților
 * PLASATĂ ÎN DOMAIN LAYER (Dependency Inversion)
 */
public interface IProcesorPlata {
    /**
     * Procesează o plată
     * @param suma Suma de plată
     * @param moneda Moneda (EUR, USD, etc.)
     * @param detalii Detalii specifice metodei de plată
     * @return true dacă plata a avut succes
     */
    boolean proceseazaPlata(double suma, String moneda, Map<String, String> detalii);

    /**
     * Verifică statusul unei plăți
     * @param transactionId ID-ul tranzacției
     * @return true dacă plata e confirmată
     */
    boolean verificaStatusPlata(String transactionId);

    /**
     * Rambursează o plată
     * @param transactionId ID-ul tranzacției
     * @param suma Suma de rambursat
     * @return true dacă rambursarea a avut succes
     */
    boolean ramburseazaPlata(String transactionId, double suma);
}