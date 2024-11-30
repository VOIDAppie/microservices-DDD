package nl.hu.inno.hulp.schoolactivities.domain;

import jakarta.persistence.*;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document
public class Internship {

    private final @Id Long id;
    private String name;
    private String description;

    private Long schoolId;

    private Long studentId;

    public Internship(Long id, String name, String description, Long schoolId, Long studentId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.schoolId = schoolId;
        this.studentId = studentId;
    }

    protected Internship() {
        this.id = 0L;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Long getSchoolId() {
        return schoolId;
    }

    public Long getStudentId() {
        return studentId;
    }

    @Override
    public String toString() {
        return "Internship{" +
                "id=" + id +
                ", name='" + name + '\'';
    }
}
