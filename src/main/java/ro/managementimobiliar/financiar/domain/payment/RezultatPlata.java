package ro.managementimobiliar.financiar.domain.payment;

import ro.managementimobiliar.common.enums.StatusPlata;

public class RezultatPlata {
    private boolean success;
    private String idTranzactie;
    private String mesaj;
    private StatusPlata status;

    public RezultatPlata(boolean success, String idTranzactie,
                         String mesaj, StatusPlata status) {
        this.success = success;
        this.idTranzactie = idTranzactie;
        this.mesaj = mesaj;
        this.status = status;
    }

    public boolean isSuccess() { return success; }
    public String getIdTranzactie() { return idTranzactie; }
    public String getMesaj() { return mesaj; }
    public StatusPlata getStatus() { return status; }

    @Override
    public String toString() {
        return "RezultatPlata{success=" + success + ", mesaj='" + mesaj + "'}";
    }
}