package nl.hu.inno.hulp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.util.UUID;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ContactPersoon {
    @JsonProperty("_id")
    private String id;
    private String name;

    private Email email;
    public ContactPersoon(String name, Email email) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.email = email;
    }

    public ContactPersoon() {
        this.id = UUID.randomUUID().toString();
    }

    public void setData(String name, String email) {
        this.name = name;
        Email newEmail = new Email();
        newEmail.verifyEmail(email);
        this.email = newEmail;
    }
}
