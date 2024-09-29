package nl.hu.inno.hulp.monoliet.Vacancies.application.DTO;

public class InternshipResponse {

    private String name;
    private String description;

    private Long schoolId;

    public InternshipResponse(String name, String description, Long schoolId) {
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
}
