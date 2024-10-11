package nl.hu.inno.hulp.schoolactivities.data.DTO;

import java.util.List;

public class InternshipCompanyResponse {

        private Long id;
        private String name;

        private List<Long> vacancieIds;

    public InternshipCompanyResponse(Long id, String name, List<Long> vacancieIds) {
        this.id = id;
        this.name = name;
        this.vacancieIds = vacancieIds;
    }

    public InternshipCompanyResponse() {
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
