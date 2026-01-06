package ro.managementimobiliar.proprietati.domain.entities;

import lombok.Data;
import ro.managementimobiliar.common.types.*;
import ro.managementimobiliar.common.enums.*;

@Data
public class Proprietate {
    private IdProprietate idProprietate;
    private Adresa adresa;
    private TipProprietate tipProprietate;
    private double suprafata;
    private double pretChirie;
    private StatusProprietate status;

    public Proprietate(IdProprietate idProprietate, Adresa adresa,
                       TipProprietate tipProprietate, double suprafata, double pretChirie) {
        this.idProprietate = idProprietate;
        this.adresa = adresa;
        this.tipProprietate = tipProprietate;
        this.suprafata = suprafata;
        this.pretChirie = pretChirie;
        this.status = StatusProprietate.DISPONIBILA;
    }
}