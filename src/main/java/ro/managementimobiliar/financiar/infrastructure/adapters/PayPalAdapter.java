package ro.managementimobiliar.financiar.infrastructure.adapters;

import ro.managementimobiliar.financiar.domain.payment.IProcesorPlata;
import ro.managementimobiliar.financiar.infrastructure.external.PayPalAPI;
import java.util.Map;

/**
 * ADAPTER PATTERN - Concrete Adapter 2
 * Adaptează PayPal API la interfața IProcesorPlata
 */
public class PayPalAdapter implements IProcesorPlata {
    private final PayPalAPI payPalAPI;

    public PayPalAdapter() {
        this.payPalAPI = new PayPalAPI();
    }

    @Override
    public boolean proceseazaPlata(double suma, String moneda, Map<String, String> detalii) {
        String email = detalii.getOrDefault("email", "customer@example.com");

        // Adaptare: PayPal cere creare + executare în 2 pași
        String paymentId = payPalAPI.createPayment(email, suma, moneda);
        return payPalAPI.executePayment(paymentId);
    }

    @Override
    public boolean verificaStatusPlata(String transactionId) {
        return payPalAPI.verifyPayment(transactionId);
    }

    @Override
    public boolean ramburseazaPlata(String transactionId, double suma) {
        return payPalAPI.issueRefund(transactionId);
    }
}