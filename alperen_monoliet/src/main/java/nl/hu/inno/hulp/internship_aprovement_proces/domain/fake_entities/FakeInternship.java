package nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities;

public class FakeInternship {

    private Long id;
    private String naam;
    private String description;

    private Long schoolId;

    public FakeInternship(Long id, String naam, String description, Long schoolId) {
        this.id = id;
        this.naam = naam;
        this.description = description;
        this.schoolId = schoolId;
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

    public Long getSchoolId() {
        return schoolId;
    }
}
