package nl.hu.inno.hulp.schoolactivities.domain;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document
public class InternshipCompany {

    private final @Id Long id;
    private String name;

    @ElementCollection
    private List<Long> vacancieIds;

    public InternshipCompany(Long id, String name, List<Long> vacancieIds) {
        this.id = id;
        this.name = name;
        this.vacancieIds = vacancieIds;
    }

    protected InternshipCompany() {
        this.id = 0L;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Long> getVacancieIds() {
        return vacancieIds;
    }

    @Override
    public String toString() {
        return "InternshipCompany{" +
                "id=" + id +
                ", name='" + name + '\'';
    }
}
