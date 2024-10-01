package nl.hu.inno.hulp.schoolactivities.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import nl.hu.inno.hulp.schoolactivities.domain.fakeEntities.FakeInternship;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.List;

@Entity
public class Student {
    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private String email;

    @ManyToOne
    @JoinColumn(name = "school_id", nullable = true)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private School school;

    @Transient
    private List<FakeInternship> internships;

    public Student() {
    }

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public void addInternship(FakeInternship internship) {
        this.internships.add(internship);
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

    public List<FakeInternship> getInternships() {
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
