package nl.hu.inno.hulp.internship_aprovement_proces.data.DTO;

public class VacancyResponse {
    private String id;
    private String name;

    public VacancyResponse(String id, String name) {
        this.id = id;
        this.name = name;
    }

    protected VacancyResponse() {}

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
