package nl.hu.inno.hulp.internship_aprovement_proces.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class CommitteeMember {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private String email;

    protected CommitteeMember() {
    }

    public CommitteeMember(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

}
