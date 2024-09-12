package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain;

import jakarta.persistence.Embeddable;

@Embeddable
public class Email {
    private String email;
    public Email(String email) {
        this.email = email;
    }

    public Email() {

    }

    private void verifyEmail() {
        //TODO
    }
}
