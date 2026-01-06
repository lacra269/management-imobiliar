package ro.managementimobiliar.financiar.domain.rapoarte;

import java.time.LocalDate;

/**
 * FACTORY METHOD PATTERN - Concrete Product 2
 */
public class RaportOcupare implements IRaport {
    private final LocalDate dataStart;
    private final LocalDate dataEnd;
    private final int totalProprietati;
    private final int proprietatiInchiriate;
    private final double rataOcupare;

    public RaportOcupare(LocalDate dataStart, LocalDate dataEnd,
                         int totalProprietati, int proprietatiInchiriate) {
        this.dataStart = dataStart;
        this.dataEnd = dataEnd;
        this.totalProprietati = totalProprietati;
        this.proprietatiInchiriate = proprietatiInchiriate;
        this.rataOcupare = totalProprietati > 0
                ? (proprietatiInchiriate * 100.0) / totalProprietati
                : 0;
    }

    @Override
    public String getTitlu() {
        return "Raport Ocupare " + dataStart + " → " + dataEnd;
    }

    @Override
    public String getContinut() {
        return """
            === RAPORT OCUPARE ===
            Perioada: %s - %s
            
            Total proprietăți: %d
            Proprietăți închiriate: %d
            Proprietăți disponibile: %d
            Rata ocupare: %.1f%%
            """.formatted(dataStart, dataEnd, totalProprietati, proprietatiInchiriate,
                totalProprietati - proprietatiInchiriate, rataOcupare);
    }

    @Override
    public String toJson() {
        return """
            {
              "tip": "ocupare",
              "perioada": {
                "start": "%s",
                "end": "%s"
              },
              "total": %d,
              "inchiriate": %d,
              "disponibile": %d,
              "rata_ocupare": %.1f
            }
            """.formatted(dataStart, dataEnd, totalProprietati, proprietatiInchiriate,
                totalProprietati - proprietatiInchiriate, rataOcupare);
    }

    @Override
    public String toCsv() {
        return "Tip,Start,End,Total,Inchiriate,Disponibile,Rata\n" +
                "Ocupare," + dataStart + "," + dataEnd + "," +
                totalProprietati + "," + proprietatiInchiriate + "," +
                (totalProprietati - proprietatiInchiriate) + "," + rataOcupare;
    }

    @Override
    public String toPdf() {
        return "[PDF] " + getContinut();
    }
}