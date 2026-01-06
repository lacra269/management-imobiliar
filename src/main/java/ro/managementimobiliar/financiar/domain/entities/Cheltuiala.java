package ro.managementimobiliar.financiar.domain.entities;

import ro.managementimobiliar.common.types.*;
import java.time.LocalDate;

public class Cheltuiala {
    private String idCheltuiala;
    private IdProprietate proprietate;
    private String tipCheltuiala;
    private Double suma;
    private LocalDate data;
    private String descriere;

    public Cheltuiala(String idCheltuiala, IdProprietate proprietate,
                      String tipCheltuiala, Double suma, LocalDate data, String descriere) {
        this.idCheltuiala = idCheltuiala;
        this.proprietate = proprietate;
        this.tipCheltuiala = tipCheltuiala;
        this.suma = suma;
        this.data = data;
        this.descriere = descriere;
    }

    public String getIdCheltuiala() { return idCheltuiala; }
    public Double getSuma() { return suma; }
    public LocalDate getData() { return data; }
    public String getTipCheltuiala() { return tipCheltuiala; }
}