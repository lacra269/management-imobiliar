package ro.managementimobiliar.financiar.infrastructure.adapters;

import ro.managementimobiliar.financiar.domain.payment.IProcesorPlata;
import ro.managementimobiliar.financiar.infrastructure.external.StripeAPI;
import java.util.Map;

/**
 * ADAPTER PATTERN - Concrete Adapter 1
 * Adaptează Stripe API la interfața IProcesorPlata
 */
public class StripeAdapter implements IProcesorPlata {
    private final StripeAPI stripeAPI;

    public StripeAdapter() {
        this.stripeAPI = new StripeAPI();
    }

    @Override
    public boolean proceseazaPlata(double suma, String moneda, Map<String, String> detalii) {
        String cardNumber = detalii.getOrDefault("cardNumber", "4242424242424242");
        String cvv = detalii.getOrDefault("cvv", "123");

        // Adaptare: API Stripe cere parametri specifici
        return stripeAPI.charge(cardNumber, cvv, suma, moneda);
    }

    @Override
    public boolean verificaStatusPlata(String transactionId) {
        return stripeAPI.checkPaymentStatus(transactionId);
    }

    @Override
    public boolean ramburseazaPlata(String transactionId, double suma) {
        return stripeAPI.refund(transactionId, suma);
    }
}