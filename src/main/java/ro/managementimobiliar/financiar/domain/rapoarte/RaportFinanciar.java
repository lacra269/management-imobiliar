package ro.managementimobiliar.financiar.domain.rapoarte;

import java.time.LocalDate;

/**
 * FACTORY METHOD PATTERN - Concrete Product 1
 */
public class RaportFinanciar implements IRaport {
    private final LocalDate dataStart;
    private final LocalDate dataEnd;
    private final double totalVenituri;
    private final double totalCheltuieli;
    private final int numarFacturi;

    public RaportFinanciar(LocalDate dataStart, LocalDate dataEnd,
                           double totalVenituri, double totalCheltuieli, int numarFacturi) {
        this.dataStart = dataStart;
        this.dataEnd = dataEnd;
        this.totalVenituri = totalVenituri;
        this.totalCheltuieli = totalCheltuieli;
        this.numarFacturi = numarFacturi;
    }

    @Override
    public String getTitlu() {
        return "Raport Financiar " + dataStart + " → " + dataEnd;
    }

    @Override
    public String getContinut() {
        return """
            === RAPORT FINANCIAR ===
            Perioada: %s - %s
            
            Total venituri: %.2f EUR
            Total cheltuieli: %.2f EUR
            Profit net: %.2f EUR
            Număr facturi: %d
            """.formatted(dataStart, dataEnd, totalVenituri, totalCheltuieli,
                totalVenituri - totalCheltuieli, numarFacturi);
    }

    @Override
    public String toJson() {
        return """
            {
              "tip": "financiar",
              "perioada": {
                "start": "%s",
                "end": "%s"
              },
              "venituri": %.2f,
              "cheltuieli": %.2f,
              "profit": %.2f,
              "facturi": %d
            }
            """.formatted(dataStart, dataEnd, totalVenituri, totalCheltuieli,
                totalVenituri - totalCheltuieli, numarFacturi);
    }

    @Override
    public String toCsv() {
        return "Tip,Start,End,Venituri,Cheltuieli,Profit,Facturi\n" +
                "Financiar," + dataStart + "," + dataEnd + "," +
                totalVenituri + "," + totalCheltuieli + "," +
                (totalVenituri - totalCheltuieli) + "," + numarFacturi;
    }

    @Override
    public String toPdf() {
        return "[PDF] " + getContinut();
    }
}
