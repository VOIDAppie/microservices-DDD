package nl.hu.inno.hulp.internship_aprovement_proces.data.DTO;

public class VacancyResponse {
    private Long id;
    private String name;

    public VacancyResponse(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    protected VacancyResponse() {}

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
