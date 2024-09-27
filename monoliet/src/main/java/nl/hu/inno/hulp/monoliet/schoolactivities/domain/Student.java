package nl.hu.inno.hulp.monoliet.schoolactivities.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Internship;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Vacancy;

import java.util.List;

@Entity
public class Student {
    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private String email;

    @ManyToOne
    @JsonBackReference
    private School school;

    @OneToMany(cascade = CascadeType.ALL)
    private List<Internship> internships;

    public Student() {
    }

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public void addStage(Internship internship) {
        this.internships.add(internship);
    }

    public Internship getInternship(Long internshipId) {
        List<Internship> correctInternship = this.internships.stream()
                .filter(internship -> (
                        internship.getId().equals(internshipId)
                )).toList();

        return correctInternship.get(0);
    }

    public List<Internship> getStages() {
        return internships;
    }

    public Student(School school) {
        this.school = school;
    }


    public Long getId() {
        return id;
    }

    public School getSchool() {
        return school;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setSchool(School school) {
        this.school = school;
    }
}
