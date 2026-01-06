package ro.managementimobiliar.common.types;

import java.util.UUID;

public record IdClient(String value) {
    public static IdClient genereaza() {
        return new IdClient(UUID.randomUUID().toString());
    }
}