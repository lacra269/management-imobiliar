package ro.managementimobiliar.financiar.infrastructure.external;

public class TransferStatus {
    private String referenceNumber;
    private String status;
    private boolean processed;

    public String getReferenceNumber() { return referenceNumber; }
    public void setReferenceNumber(String referenceNumber) { this.referenceNumber = referenceNumber; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public boolean isProcessed() { return processed; }
    public void setProcessed(boolean processed) { this.processed = processed; }
}