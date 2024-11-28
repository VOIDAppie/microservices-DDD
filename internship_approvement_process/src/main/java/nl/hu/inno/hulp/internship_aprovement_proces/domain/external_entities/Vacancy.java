package nl.hu.inno.hulp.internship_aprovement_proces.domain.external_entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Embeddable;

@Embeddable
public class Vacancy {
    @JsonProperty("id")
    private Long vacancy_id;
    @JsonProperty("name")
    private String vacancyTitle;

    protected Vacancy(){}

    public Vacancy(Long vacancy_id, String vacancyTitle) {
        this.vacancy_id = vacancy_id;
        this.vacancyTitle = vacancyTitle;
    }

    public Long getVacancy_id() {
        return vacancy_id;
    }

    public String getVacancyTitle() {
        return vacancyTitle;
    }


    @Override
    public String toString() {
        return "FakeVacancy{" +
                "id=" + vacancy_id +
                ", title='" + vacancyTitle + '\'' +
                '}';
    }
}
