package nl.hu.inno.hulp.monoliet.schoolactivities.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Internship {

    @Id
    @GeneratedValue
    private Long id;

    public Internship() {
    }

    public Long getId() {
        return id;
    }
}
