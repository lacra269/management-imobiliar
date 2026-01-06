package ro.managementimobiliar.common.types;

import java.util.UUID;

public record IdFactura(String value) {
    public static IdFactura genereaza() {
        return new IdFactura(UUID.randomUUID().toString());
    }
}