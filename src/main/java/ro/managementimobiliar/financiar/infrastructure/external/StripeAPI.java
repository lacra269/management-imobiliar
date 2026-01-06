package ro.managementimobiliar.financiar.infrastructure.external;

/**
 * ADAPTER PATTERN - Adaptee 1
 * API extern Stripe (simulat)
 */
public class StripeAPI {

    public boolean charge(String cardNumber, String cvv, double amount, String currency) {
        System.out.println("  [Stripe API] Processing charge: " + amount + " " + currency);
        System.out.println("  [Stripe API] Card: " + cardNumber);
        // Simulare succes
        return true;
    }

    public boolean checkPaymentStatus(String chargeId) {
        System.out.println("  [Stripe API] Checking status for: " + chargeId);
        return true;
    }

    public boolean refund(String chargeId, double amount) {
        System.out.println("  [Stripe API] Refunding: " + amount + " for " + chargeId);
        return true;
    }
}
