package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class ContactPersoon {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    @Embedded
    private Email email;
    public ContactPersoon(String name, Email email) {
        this.name = name;
        this.email = email;
    }

    public ContactPersoon() {

    }

    public void setData(String name, String email) {
        this.name = name;
        Email newEmail = new Email();
        newEmail.verifyEmail(email);
        this.email = newEmail;
    }
}
