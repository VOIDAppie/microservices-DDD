package nl.hu.inno.hulp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class InternshipCompany {

    @JsonProperty("_id")
    private String id;

    @JsonProperty("_rev")
    private String rev;
    private String name;

    private Adress adress;

    private ContactPersoon contactPersoon;

    private List<Vacancy> vacancy;

    public InternshipCompany(String name, Adress adress) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.adress = adress;
        this.vacancy = new ArrayList<>();
    }

    public InternshipCompany(String id, String name, Adress adress) {
        this.id = id;
        this.name = name;
        this.adress = adress;
        this.vacancy = new ArrayList<>();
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

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Vacancy> getVacancies() {
        return vacancy == null ? new ArrayList<>() : vacancy;
    }
    public void setVacancy(List<Vacancy> vacancies) {
        this.vacancy = new ArrayList<>(vacancies);
    }
}
