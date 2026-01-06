package ro.managementimobiliar.financiar.infrastructure.external;

public class StripePaymentService {
    public StripeChargeResponse charge(double amount, String currency,
                                       String cardToken, String description) {
        System.out.println("  → Stripe API: charge(" + amount + " " + currency + ")");
        StripeChargeResponse response = new StripeChargeResponse();
        response.setId("ch_" + System.currentTimeMillis());
        response.setAmount(amount);
        response.setStatus("succeeded");
        return response;
    }

    public StripeChargeResponse retrieve(String chargeId) {
        StripeChargeResponse response = new StripeChargeResponse();
        response.setId(chargeId);
        response.setStatus("succeeded");
        return response;
    }

    public StripeRefundResponse refund(String chargeId) {
        StripeRefundResponse response = new StripeRefundResponse();
        response.setId("re_" + System.currentTimeMillis());
        response.setStatus("succeeded");
        return response;
    }
}
