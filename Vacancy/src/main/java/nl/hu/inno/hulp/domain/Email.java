package nl.hu.inno.hulp.domain;

import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable
public class Email {
    private String email;
    public Email(String email) {
        this.email = email;
    }

    public Email() {

    }

    public void verifyEmail(String email) {
        //TODO

        this.email = email;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Email email1 = (Email) o;
        return Objects.equals(email, email1.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }
}
