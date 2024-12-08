package nl.hu.inno.hulp.schoolactivities.domain;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;


public class InternshipCompany {

    private final @Id String id;
    private String name;

    @ElementCollection
    private List<String> vacancieIds;

    public InternshipCompany(String id, String name, List<String> vacancieIds) {
        this.id = id;
        this.name = name;
        this.vacancieIds = vacancieIds;
    }

    protected InternshipCompany() {
        this.id = "";
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<String> getVacancieIds() {
        return vacancieIds;
    }

    @Override
    public String toString() {
        return "InternshipCompany{" +
                "id=" + id +
                ", name='" + name + '\'';
    }
}
