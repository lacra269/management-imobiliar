package ro.managementimobiliar.common.types;

import java.util.UUID;

public record IdContract(String value) {
    public static IdContract genereaza() {
        return new IdContract(UUID.randomUUID().toString());
    }
}
