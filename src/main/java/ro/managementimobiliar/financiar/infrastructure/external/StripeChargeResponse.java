// DTO-uri Stripe (același pachet)
package ro.managementimobiliar.financiar.infrastructure.external;

public class StripeChargeResponse {
    private String id;
    private double amount;
    private String status;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}