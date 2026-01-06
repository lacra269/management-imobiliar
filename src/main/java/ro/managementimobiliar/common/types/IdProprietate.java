package ro.managementimobiliar.common.types;

import java.util.UUID;

public record IdProprietate(String value) {
    public static IdProprietate genereaza() {
        return new IdProprietate(UUID.randomUUID().toString());
    }

    public static IdProprietate of(String value) {
        return new IdProprietate(value);
    }
}