package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class InternshipCompany {

    @Id
    @GeneratedValue
    private Long id;
    private String name;
    @Embedded
    private Adress adress;

    @OneToOne(cascade = CascadeType.ALL)
    private ContactPersoon contactPersoon;

    @OneToMany(cascade = CascadeType.ALL)
    private List<Stage> stage;

    public InternshipCompany(String name) {
        this.name = name;
    }

    public InternshipCompany() {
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

    public void setName(String name) {
        this.name = name;
    }

    public List<Stage> getStages() {
        return stage;
    }
    public void setStage(List<Stage> stages) {
        List<Stage> stageList = new ArrayList<>();
        for (Stage stage :  stages) {
            stage.setInternshipCompany(name);
            stageList.add(stage);
        }

        this.stage = stageList;
    }
}
