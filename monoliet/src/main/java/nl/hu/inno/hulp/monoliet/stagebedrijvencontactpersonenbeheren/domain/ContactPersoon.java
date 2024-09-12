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
    private String naam;
    @Embedded
    private Email email;
    public ContactPersoon(String naam, Email email) {
        this.naam = naam;
        this.email = email;
    }

    public ContactPersoon() {

    }
}
