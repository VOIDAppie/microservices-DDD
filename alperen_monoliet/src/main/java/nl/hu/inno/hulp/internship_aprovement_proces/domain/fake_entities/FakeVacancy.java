package nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities;

import jakarta.persistence.Embeddable;

public class FakeVacancy {
    private Long vacancy_id;
    private String title;

    protected FakeVacancy(){}

    public FakeVacancy(Long vacancy_id, String title) {
        this.vacancy_id = vacancy_id;
        this.title = title;
    }

    public Long getVacancy_id() {
        return vacancy_id;
    }

    public String getTitle() {
        return title;
    }


    @Override
    public String toString() {
        return "FakeVacancy{" +
                "id=" + vacancy_id +
                ", title='" + title + '\'' +
                '}';
    }
}
