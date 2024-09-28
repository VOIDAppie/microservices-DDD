package nl.hu.inno.hulp.monoliet.Vacancies.domain;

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
    private List<Vacancy> vacancy;

    public InternshipCompany(String name, Adress adress) {
        this.name = name;
        this.adress = adress;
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

    public void addVacancy(Vacancy vacancy) {
        this.vacancy.add(vacancy);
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

    public List<Vacancy> getVacancies() {
        return vacancy;
    }
    public void setStage(List<Vacancy> vacancies) {
        this.vacancy = new ArrayList<>(vacancies);
    }
}
