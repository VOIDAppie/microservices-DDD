package nl.hu.inno.hulp.domain;

import nl.hu.inno.hulp.domain.Internship;

import java.util.List;

public class Student {
    private Long id;

    private String name;

    private Long schoolId;
    private List<Internship> internships;

    public Student(Long id, String name, Long schoolId, List<Internship> internships) {
        this.id = id;
        this.name = name;
        this.schoolId = schoolId;
        this.internships = internships;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Long getSchoolId() {
        return schoolId;
    }

    public List<Internship> getInternships() {
        return internships;
    }
}
