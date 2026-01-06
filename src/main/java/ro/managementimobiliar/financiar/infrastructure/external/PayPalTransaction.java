package ro.managementimobiliar.financiar.infrastructure.external;

public class PayPalTransaction {
    private String transactionId;
    private String state;
    private double amount;

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
}