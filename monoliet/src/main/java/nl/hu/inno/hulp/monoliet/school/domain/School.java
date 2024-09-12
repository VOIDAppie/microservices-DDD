package nl.hu.inno.hulp.monoliet.school.domain;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import nl.hu.inno.hulp.monoliet.Adress;

@Entity
public class School {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    @Embedded
    private Adress adres;

    public School(Long id, String name, Adress adres) {
        this.id = id;
        this.name = name;
        this.adres = adres;
    }

    public School(String name, Adress adres) {
        this.name = name;
        this.adres = adres;
    }

    protected School() {
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Adress getAdres() {
        return adres;
    }
}
