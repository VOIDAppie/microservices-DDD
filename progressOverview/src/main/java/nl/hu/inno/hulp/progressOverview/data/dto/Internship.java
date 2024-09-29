package nl.hu.inno.hulp.progressOverview.data.dto;

public class Internship {
    private Long id;

    private String name;
    private String description;

    private Long schoolId;
    private Long studentId;

    public Internship(String name, String description, Long schoolId) {
        this.name = name;
        this.description = description;
        this.schoolId = schoolId;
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

    public Long getId() {
        return id;
    }
    public Long getStudentId(){
        return studentId;
    }
}