package nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities;

public class FakeVacancy {
    private Long vacancy_id;
    private String vacancyTitle;

    protected FakeVacancy(){}

    public FakeVacancy(Long vacancy_id, String vacancyTitle) {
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
