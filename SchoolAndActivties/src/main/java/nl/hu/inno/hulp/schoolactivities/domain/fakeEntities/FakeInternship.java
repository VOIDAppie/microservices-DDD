package nl.hu.inno.hulp.schoolactivities.domain.fakeEntities;

public class FakeInternship {

    private Long id;
    private String name;
    private String description;

    private Long schoolId;

    private Long studentId;

    public FakeInternship(Long id, String name, String description, Long schoolId, Long studentId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.schoolId = schoolId;
        this.studentId = studentId;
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
}
