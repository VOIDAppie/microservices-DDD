package nl.hu.inno.hulp.monoliet.school.domain;

import jakarta.persistence.*;
import nl.hu.inno.hulp.monoliet.Adress;
import nl.hu.inno.hulp.monoliet.school.Internship;

import java.util.ArrayList;
import java.util.List;

@Entity
public class School {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    @Embedded
    private Adress adress;

    @OneToMany(cascade = CascadeType.ALL)
    private List<Internship> internships = new ArrayList<>();

    public School(Long id, String name, Adress adress) {
        this.id = id;
        this.name = name;
        this.adress = adress;
    }

    public School(String name, Adress adress) {
        this.name = name;
        this.adress = adress;
    }

    public School(String name, Adress adress, List<Internship> internships) {
        this.name = name;
        this.adress = adress;
        this.internships = internships;
    }

    protected School() {
    }

    public void updateSchool(String name, Adress adress) {
        if (name != null) {
            this.name = name;
        }
        if (adress != null) {
            this.adress = adress;
        }
    }

    public void addInternship(Internship internship) {
        if (!this.internships.contains(internship)) {
            this.internships.add(internship);
        }
    }

    public int countInternships() {
        return this.internships.size();
    }

    public void removeInternship(Internship internship) {
        this.internships.remove(internship);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Adress getAdress() {
        return adress;
    }

    public List<Internship> getInternships() {
        return internships;
    }
}
