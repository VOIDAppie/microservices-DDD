package nl.hu.inno.hulp.schoolactivities.domain;

import jakarta.persistence.Id;

public class Internship {

    private @Id String id;
    private String name;
    private String description;

    private String schoolId;

    private String studentId;

    public Internship(String id, String name, String description, String schoolId, String studentId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.schoolId = schoolId;
        this.studentId = studentId;
    }

    public Internship(String name, String description, String schoolId, String studentId) {
        this.name = name;
        this.description = description;
        this.schoolId = schoolId;
        this.studentId = studentId;
    }



    protected Internship() {
        this.id = "";
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getSchoolId() {
        return schoolId;
    }

    public String getStudentId() {
        return studentId;
    }

    @Override
    public String toString() {
        return "Internship{" +
                "id=" + id +
                ", name='" + name + '\'';
    }
}
