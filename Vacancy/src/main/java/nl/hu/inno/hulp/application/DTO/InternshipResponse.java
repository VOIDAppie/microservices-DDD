package nl.hu.inno.hulp.application.DTO;

public class InternshipResponse {
    private Long id;

    private String name;
    private String description;

    private Long schoolId;

    public InternshipResponse(Long id, String name, String description, Long schoolId) {
        this.id = id;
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
}