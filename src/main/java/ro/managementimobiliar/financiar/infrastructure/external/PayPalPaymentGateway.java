package ro.managementimobiliar.financiar.infrastructure.external;

import java.time.LocalDateTime;

public class PayPalPaymentGateway {
    public PayPalTransaction createPayment(PayPalPaymentRequest request) {
        System.out.println("  → PayPal API: createPayment(" + request.getAmount() + ")");
        PayPalTransaction transaction = new PayPalTransaction();
        transaction.setTransactionId("PAY-" + System.currentTimeMillis());
        transaction.setState("approved");
        transaction.setAmount(request.getAmount());
        return transaction;
    }

    public PayPalTransaction getPaymentDetails(String transactionId) {
        PayPalTransaction transaction = new PayPalTransaction();
        transaction.setTransactionId(transactionId);
        transaction.setState("approved");
        transaction.setAmount(500.0);
        return transaction;
    }

    public PayPalRefund refundPayment(String transactionId, double amount) {
        PayPalRefund refund = new PayPalRefund();
        refund.setRefundId("REF-" + System.currentTimeMillis());
        refund.setState("completed");
        return refund;
    }
}