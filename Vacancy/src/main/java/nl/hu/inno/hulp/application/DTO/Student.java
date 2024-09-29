package nl.hu.inno.hulp.application.DTO;

import nl.hu.inno.hulp.domain.Internship;

import java.util.List;

public class Student {
    private Long studentId;
    private List<Internship> internships;

    public Student(Long studentId, List<Internship> internships) {
        this.studentId = studentId;
        this.internships = internships;
    }

    public Long getStudentId() {
        return studentId;
    }

    public List<Internship> getInternships() {
        return internships;
    }
}
