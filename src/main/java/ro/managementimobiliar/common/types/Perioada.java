package ro.managementimobiliar.common.types;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public record Perioada(LocalDate dataStart, LocalDate dataEnd) {

    public Perioada {
        if (dataEnd.isBefore(dataStart)) {
            throw new IllegalArgumentException("Data sfârșit trebuie după data start");
        }
    }

    public int getDurataLuni() {
        return (int) ChronoUnit.MONTHS.between(dataStart, dataEnd);
    }

    public boolean contine(LocalDate data) {
        return !data.isBefore(dataStart) && !data.isAfter(dataEnd);
    }
}