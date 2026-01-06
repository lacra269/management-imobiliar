package ro.managementimobiliar.clienti.domain.valueobjects;

import java.util.Objects;

public class Email {
    private final String adresaEmail;

    public Email(String adresaEmail) {
        if (!isValidEmail(adresaEmail)) {
            throw new IllegalArgumentException("Adresa de email invalida");
        }
        this.adresaEmail = adresaEmail;
    }

    public static boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    public String getAdresaEmail() {
        return adresaEmail;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Email)) return false;
        Email email = (Email) o;
        return Objects.equals(adresaEmail, email.adresaEmail);
    }

    @Override
    public int hashCode() {
        return Objects.hash(adresaEmail);
    }

    @Override
    public String toString() {
        return adresaEmail;
    }
}