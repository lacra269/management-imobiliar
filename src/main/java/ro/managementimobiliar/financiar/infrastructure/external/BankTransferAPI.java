package ro.managementimobiliar.financiar.infrastructure.external;

/**
 * ADAPTER PATTERN - Adaptee 3
 * API extern Transfer Bancar (simulat)
 */
public class BankTransferAPI {

    public boolean initiateTransfer(String iban, String beneficiary, double sum, String currency) {
        System.out.println("  [Bank Transfer API] Initiating transfer");
        System.out.println("  [Bank Transfer API] To: " + beneficiary + " (" + iban + ")");
        System.out.println("  [Bank Transfer API] Amount: " + sum + " " + currency);
        return true;
    }

    public String getTransferStatus(String transferId) {
        System.out.println("  [Bank Transfer API] Status for: " + transferId);
        return "COMPLETED";
    }

    public boolean cancelTransfer(String transferId) {
        System.out.println("  [Bank Transfer API] Cancelling: " + transferId);
        return true;
    }
}
