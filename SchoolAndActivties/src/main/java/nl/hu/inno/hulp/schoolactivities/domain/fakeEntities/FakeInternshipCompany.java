package nl.hu.inno.hulp.schoolactivities.domain.fakeEntities;

import java.util.List;

public class FakeInternshipCompany {

        private Long id;
        private String name;

        private List<Long> vacancieIds;

    public FakeInternshipCompany(Long id, String name, List<Long> vacancieIds) {
        this.id = id;
        this.name = name;
        this.vacancieIds = vacancieIds;
    }

    public FakeInternshipCompany() {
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
