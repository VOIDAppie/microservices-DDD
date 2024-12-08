package nl.hu.inno.hulp.domain;

import nl.hu.inno.hulp.domain.Internship;

import java.util.List;

public class Student {
    private String id;

    private String name;

    private String schoolId;
    private List<Internship> internships;

    public Student(String id, String name, String schoolId, List<Internship> internships) {
        this.id = id;
        this.name = name;
        this.schoolId = schoolId;
        this.internships = internships;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSchoolId() {
        return schoolId;
    }

    public List<Internship> getInternships() {
        return internships;
    }
}
