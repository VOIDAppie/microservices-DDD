package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class StageOpdracht {

    @Id
    @GeneratedValue
    private Long id;
    private String naam;
    private String description;

    public StageOpdracht(String naam, String description) {
        this.naam = naam;
        this.description = description;
    }

    public StageOpdracht() {

    }


}
