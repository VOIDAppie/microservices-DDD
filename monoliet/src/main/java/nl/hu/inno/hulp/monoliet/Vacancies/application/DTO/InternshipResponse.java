package nl.hu.inno.hulp.monoliet.Vacancies.application.DTO;

public class InternshipResponse {

    private String name;
    private String description;

    public InternshipResponse(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}
