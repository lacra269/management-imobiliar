package ro.managementimobiliar.financiar.infrastructure.adapters;

import ro.managementimobiliar.financiar.domain.payment.IProcesorPlata;
import ro.managementimobiliar.financiar.infrastructure.external.BankTransferAPI;
import java.util.Map;

/**
 * ADAPTER PATTERN - Concrete Adapter 3
 * Adaptează Bank Transfer API la interfața IProcesorPlata
 */
public class TransferBancarAdapter implements IProcesorPlata {
    private final BankTransferAPI bankAPI;

    public TransferBancarAdapter() {
        this.bankAPI = new BankTransferAPI();
    }

    @Override
    public boolean proceseazaPlata(double suma, String moneda, Map<String, String> detalii) {
        String iban = detalii.getOrDefault("iban", "RO49AAAA1B31007593840000");
        String beneficiary = detalii.getOrDefault("beneficiary", "Company SRL");

        // Adaptare: Bank API cere IBAN și beneficiar
        return bankAPI.initiateTransfer(iban, beneficiary, suma, moneda);
    }

    @Override
    public boolean verificaStatusPlata(String transactionId) {
        String status = bankAPI.getTransferStatus(transactionId);
        return "COMPLETED".equals(status);
    }

    @Override
    public boolean ramburseazaPlata(String transactionId, double suma) {
        return bankAPI.cancelTransfer(transactionId);
    }
}