package nl.hu.inno.hulp.schoolactivities.domain;

import jakarta.persistence.*;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

public class Student {
    @Id
    @GeneratedValue
    private String id;
    private String name;
    private String email;
    private List<Internship> internships;

    public Student() {
    }

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
        this.internships = new ArrayList<>();
    }

    public void addInternship(Internship internship) {
        if (!internships.contains(internship)) {
            internships.add(internship);
        }
    }

    public void updateStudent(String name, String email) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
        if (email != null && !email.isEmpty()) {
            this.email = email;
        }
    }

    public List<Internship> getInternships() {
        return internships;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
