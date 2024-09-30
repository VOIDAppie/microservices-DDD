package nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities;

public class FakeVacancy {
    private Long id;
    private String title;

    protected FakeVacancy(){}

    public FakeVacancy(Long id, String title) {
        this.id = id;
        this.title = title;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return "FakeVacancy{" +
                "id=" + id +
                ", title='" + title + '\'' +
                '}';
    }
}
