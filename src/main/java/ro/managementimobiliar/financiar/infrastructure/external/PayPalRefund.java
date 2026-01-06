package ro.managementimobiliar.financiar.infrastructure.external;

public class PayPalRefund {
    private String refundId;
    private String state;

    public String getRefundId() { return refundId; }
    public void setRefundId(String refundId) { this.refundId = refundId; }
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
}