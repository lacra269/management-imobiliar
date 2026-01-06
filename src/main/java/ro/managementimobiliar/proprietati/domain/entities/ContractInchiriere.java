package ro.managementimobiliar.proprietati.domain.entities;

import lombok.Data;
import ro.managementimobiliar.common.types.*;
import ro.managementimobiliar.common.enums.StatusContract;
import ro.managementimobiliar.proprietati.domain.strategy.IStrategieCalculChirie;

@Data
public class ContractInchiriere {
    private IdContract idContract;
    private IdProprietate idProprietate;
    private IdClient idClient;
    private Perioada perioadaInchiriere;
    private double pretBaza;
    private StatusContract status;

    // ⭐ STRATEGY PATTERN - Strategia de calcul chirie
    private IStrategieCalculChirie strategieCalculChirie;

    public ContractInchiriere(IdContract idContract, IdProprietate idProprietate,
                              IdClient idClient, Perioada perioadaInchiriere, double pretBaza) {
        this.idContract = idContract;
        this.idProprietate = idProprietate;
        this.idClient = idClient;
        this.perioadaInchiriere = perioadaInchiriere;
        this.pretBaza = pretBaza;
        this.status = StatusContract.ACTIV;
    }

    // ⭐ STRATEGY PATTERN în acțiune - delegare către strategie
    public double calculeazaChirie() {
        if (strategieCalculChirie == null) {
            return pretBaza; // Fallback la preț bază
        }
        return strategieCalculChirie.calculeaza(pretBaza);
    }
}
