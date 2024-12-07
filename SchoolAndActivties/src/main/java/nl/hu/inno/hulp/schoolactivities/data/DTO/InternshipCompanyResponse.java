package nl.hu.inno.hulp.schoolactivities.data.DTO;

import java.util.List;

public class InternshipCompanyResponse {

        private String id;
        private String name;

        private List<String> vacancieIds;

    public InternshipCompanyResponse(String id, String name, List<String> vacancieIds) {
        this.id = id;
        this.name = name;
        this.vacancieIds = vacancieIds;
    }

    public InternshipCompanyResponse() {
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
