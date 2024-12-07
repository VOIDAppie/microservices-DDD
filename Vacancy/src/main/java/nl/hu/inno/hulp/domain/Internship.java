package nl.hu.inno.hulp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.util.UUID;

public class Internship {

    @JsonProperty("_id")
    private String id;

    private String schoolId;
    private String naam;
    private String description;
    private InternshipProgress internshipProgress;
    private String studentId;

    public Internship(String naam, String studentId, String schoolId, String description) {
        this.id = UUID.randomUUID().toString();
        this.naam = naam;
        this.studentId = studentId;
        this.schoolId = schoolId;
        this.description = description;
        this.internshipProgress = InternshipProgress.IN_PROGRESS;
    }

    public Internship(String id, String naam, String studentId, String schoolId, String description) {
        this.id = id;
        this.naam = naam;
        this.studentId = studentId;
        this.schoolId = schoolId;
        this.description = description;
        this.internshipProgress = InternshipProgress.IN_PROGRESS;
    }



    protected Internship() {
        this.id = UUID.randomUUID().toString();
    }

    public String getNaam() {
        return naam;
    }

    public String getId() {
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

    public void setSchoolId(String schoolId) {
        this.schoolId = schoolId;
    }

    public String getSchoolId() {
        return schoolId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
}
