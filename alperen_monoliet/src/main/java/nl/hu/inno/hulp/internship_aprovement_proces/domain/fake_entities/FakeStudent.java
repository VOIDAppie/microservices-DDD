package nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities;

public class FakeStudent {
    private Long id;
    private String name;
    private String email;

    public FakeStudent(Long id, String name, String email) {
        this.name = name;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
