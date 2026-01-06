package ro.managementimobiliar.financiar.infrastructure.external;

import java.time.LocalDate;

public class TransferBancarService {
    public TransferResult executeTransfer(String ibanFrom, String ibanTo,
                                          double amount, String reference) {
        System.out.println("  → Bank Transfer: " + amount + " EUR");
        TransferResult result = new TransferResult();
        result.setReferenceNumber("TRF" + System.currentTimeMillis());
        result.setSuccess(true);
        result.setMessage("Transfer executat cu succes");
        return result;
    }

    public TransferStatus checkTransferStatus(String referenceNumber) {
        TransferStatus status = new TransferStatus();
        status.setReferenceNumber(referenceNumber);
        status.setStatus("COMPLETED");
        status.setProcessed(true);
        return status;
    }
}