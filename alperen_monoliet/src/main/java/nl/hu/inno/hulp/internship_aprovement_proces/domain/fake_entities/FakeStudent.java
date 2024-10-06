package nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities;

import jakarta.persistence.Embeddable;

@Embeddable
public class FakeStudent {
    private Long id;
    private String name;
    private String email;

    protected FakeStudent(){

    }

    public FakeStudent(Long id, String name, String email) {
        this.id = id;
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

    public void setId(Long id) {
        this.id = id;
    }
}
