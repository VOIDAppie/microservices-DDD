package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Internship {

    @Id
    @GeneratedValue
    private Long id;
    private String naam;
    private String description;
    private InternshipProgress internshipProgress;

    public Internship(String naam, String description) {
        this.naam = naam;
        this.description = description;
    }

    protected Internship() {

    }

    public String getNaam() {
        return naam;
    }

    public Long getId() {
        return id;
    }

    public void setInternshipProgress(InternshipProgress internshipProgress) {
        this.internshipProgress = internshipProgress;
    }

    public String getDescription() {
        return description;
    }


    public InternshipProgress getInternshipProgress() {
        return internshipProgress;
    }
}
