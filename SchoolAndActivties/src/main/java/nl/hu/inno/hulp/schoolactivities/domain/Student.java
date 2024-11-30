package nl.hu.inno.hulp.schoolactivities.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document
public class Student {
    @Id
    @GeneratedValue
    private String id;

    private String name;
    private String email;

    private School school;

    @Transient
    private List<Internship> internships;

    public Student() {
    }

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public void addInternship(Internship internship) {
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

    public List<Internship> getInternships() {
        return internships;
    }

    public Student(School school) {
        this.school = school;
    }


    public String getId() {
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
