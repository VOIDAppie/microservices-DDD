package nl.hu.inno.hulp.application.DTO;

import nl.hu.inno.hulp.domain.Internship;

import java.util.List;

public class Student {
    private Long id;

    private String name;
    private List<Internship> internships;

    public Student(Long id, String name, List<Internship> internships) {
        this.id = id;
        this.name = name;
        this.internships = internships;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Internship> getInternships() {
        return internships;
    }
}
