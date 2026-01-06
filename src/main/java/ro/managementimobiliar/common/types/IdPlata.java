package ro.managementimobiliar.common.types;

import java.util.UUID;

public record IdPlata(String value) {
    public static IdPlata genereaza() {
        return new IdPlata(UUID.randomUUID().toString());
    }
}