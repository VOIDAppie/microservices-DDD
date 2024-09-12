package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class StageBedrijf {

    @Id
    @GeneratedValue
    private Long id;
    private String name;
    @Embedded
    private Adress adress;

    @OneToOne
    private ContactPersoon contactPersoon;

    @OneToMany
    private List<Stage> stage;

    public StageBedrijf(String name, Adress adress, ContactPersoon contactPersoon, List<Stage> stage) {
        this.name = name;
        this.adress = adress;
        this.contactPersoon = contactPersoon;
        this.stage = stage;
    }

    public StageBedrijf() {
    }
}
