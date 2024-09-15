package nl.hu.inno.hulp.monoliet.schoolactivities.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class StudentSchoolActivities {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    @JsonBackReference
    private School school;

    public StudentSchoolActivities() {
    }

    public StudentSchoolActivities(School school) {
        this.school = school;
    }

    public void performActivityOne() {
        school.registerActivity(this.id, "ACTION-1");
    }

    public void performActivityTwo() {
        school.registerActivity(this.id, "ACTION-2");
    }

    public Long getId() {
        return id;
    }

    public School getSchool() {
        return school;
    }

    public void setSchool(School school) {
        this.school = school;
    }
}
