package nl.hu.inno.hulp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.google.gson.annotations.SerializedName;
import jakarta.persistence.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class InternshipCompany implements Serializable {

    @SerializedName("_id")
    private String id;

    @SerializedName("_rev")
    private String revision;

    private String name;

    private Adress adress;

    private ContactPersoon contactPersoon;

    private List<Vacancy> vacancy;

    public InternshipCompany(String name, Adress adress) {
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

    public void setId(String id) {
        this.id = id;
    }

    public String getRevision() {
        return revision;
    }

    public void setRevision(String revision) {
        this.revision = revision;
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
