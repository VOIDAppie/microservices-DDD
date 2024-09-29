package nl.hu.inno.hulp.schoolactivities.domain.fakeEntities;

public class FakeInternship {

    private Long id;
    private String naam;
    private String description;

    public FakeInternship(Long id, String naam, String description) {
        this.id = id;
        this.naam = naam;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public String getNaam() {
        return naam;
    }

    public String getDescription() {
        return description;
    }
}
