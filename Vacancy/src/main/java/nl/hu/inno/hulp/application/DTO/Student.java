package nl.hu.inno.hulp.application.DTO;

import nl.hu.inno.hulp.domain.Internship;

import java.util.List;

public class Student {
    private Long id;
    private List<Internship> internships;

    public Student(Long id, List<Internship> internships) {
        this.id = id;
        this.internships = internships;
    }

    public Long getId() {
        return id;
    }

    public List<Internship> getInternships() {
        return internships;
    }
}
