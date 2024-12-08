package nl.hu.inno.hulp.application.DTO.responses;

import nl.hu.inno.hulp.domain.Vacancy;

import java.util.List;

public class InternshipCompanyResponse {
    private String id;
    private String name;

    private List<String> vacancieIds;

    public InternshipCompanyResponse(String id, String name, List<String> vacancies) {
        this.id = id;
        this.name = name;
        this.vacancieIds = vacancies;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<String> getVacancieIds() {
        return vacancieIds;
    }
}
