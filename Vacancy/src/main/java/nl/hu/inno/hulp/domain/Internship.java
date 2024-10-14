package nl.hu.inno.hulp.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Internship {

    @Id
    @GeneratedValue
    private Long id;
    private Long schoolId;
    private String naam;
    private String description;
    private InternshipProgress internshipProgress;
    private Long studentId;

    public Internship(String naam, Long studentId, Long schoolId, String description) {
        this.naam = naam;
        this.studentId = studentId;
        this.schoolId = schoolId;
        this.description = description;
        this.internshipProgress = InternshipProgress.IN_PROGRESS;
    }



    protected Internship() {

    }

    public String getNaam() {
        return naam;
    }

    public Long getId() {
        return id;
    }

    public void setInternshipProgress(InternshipProgress internshipProgress) {
        this.internshipProgress = internshipProgress;
    }

    public String getDescription() {
        return description;
    }


    public InternshipProgress getInternshipProgress() {
        return internshipProgress;
    }

    public void setSchoolId(Long schoolId) {
        this.schoolId = schoolId;
    }

    public Long getSchoolId() {
        return schoolId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }
}
