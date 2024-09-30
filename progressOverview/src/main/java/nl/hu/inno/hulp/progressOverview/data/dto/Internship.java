package nl.hu.inno.hulp.progressOverview.data.dto;

public class Internship {
    private Long id;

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