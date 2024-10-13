package nl.hu.inno.hulp.internship_aprovement_proces.domain.external_entities;

import jakarta.persistence.Embeddable;

@Embeddable
public class Student {
    private Long id;
    private String name;
    private String email;

    protected Student(){

    }

    public Student(Long id, String name, String email) {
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


}
