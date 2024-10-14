package nl.hu.inno.hulp.application.DTO.responses;

import nl.hu.inno.hulp.domain.Vacancy;

import java.util.List;

public class InternshipCompanyResponse {
    private Long id;
    private String name;

    private List<Long> vacancieIds;

    public InternshipCompanyResponse(Long id, String name, List<Long> vacancies) {
        this.id = id;
        this.name = name;
        this.vacancieIds = vacancies;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Long> getVacancieIds() {
        return vacancieIds;
    }
}
