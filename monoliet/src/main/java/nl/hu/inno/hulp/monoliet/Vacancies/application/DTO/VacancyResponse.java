package nl.hu.inno.hulp.monoliet.Vacancies.application.DTO;

public class VacancyResponse {
    private Long id;
    private String name;
    public VacancyResponse(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
