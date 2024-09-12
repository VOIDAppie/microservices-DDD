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

    public void createBedrijf(String name) {
        this.name = name;
    }

    public void setAdress(Adress adress) {
        this.adress = adress;
    }

    public void setContactPersoon(ContactPersoon contactPersoon) {
        this.contactPersoon = contactPersoon;
    }

    public void addStage(Stage stage) {
        this.stage.add(stage);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
