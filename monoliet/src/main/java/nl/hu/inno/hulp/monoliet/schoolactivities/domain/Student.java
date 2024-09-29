package nl.hu.inno.hulp.monoliet.schoolactivities.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import nl.hu.inno.hulp.monoliet.Vacancies.domain.Internship;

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

    public Student(String name, String email, School school) {
        this.name = name;
        this.email = email;
        this.school = school;
    }

    public void updateStudent(String name, String email, School school) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
        if (email != null && !email.isEmpty()) {
            this.email = email;
        }
        if (school != null) {
            this.school = school;
        }
    }

    public void addStage(Internship stage) {
        this.internships.add(stage);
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
