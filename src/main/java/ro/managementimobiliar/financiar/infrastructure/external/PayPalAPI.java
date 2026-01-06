package ro.managementimobiliar.financiar.infrastructure.external;

/**
 * ADAPTER PATTERN - Adaptee 2
 * API extern PayPal (simulat)
 */
public class PayPalAPI {

    public String createPayment(String email, double total, String curr) {
        System.out.println("  [PayPal API] Creating payment: " + total + " " + curr);
        System.out.println("  [PayPal API] Email: " + email);
        return "PP-" + System.currentTimeMillis(); // Payment ID
    }

    public boolean executePayment(String paymentId) {
        System.out.println("  [PayPal API] Executing payment: " + paymentId);
        return true;
    }

    public boolean verifyPayment(String paymentId) {
        System.out.println("  [PayPal API] Verifying: " + paymentId);
        return true;
    }

    public boolean issueRefund(String paymentId) {
        System.out.println("  [PayPal API] Issuing refund for: " + paymentId);
        return true;
    }
}