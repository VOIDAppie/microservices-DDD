package nl.hu.inno.hulp.schoolactivities.domain;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import nl.hu.inno.hulp.schoolactivities.domain.fakeEntities.FakeInternship;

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

    @Transient
    private List<FakeInternship> internships = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Student> students = new ArrayList<>();

    @OneToMany(cascade = CascadeType.ALL)
    private List<Activity> activities;

    public School(Long id, String name, Adress adress) {
        this.id = id;
        this.name = name;
        this.adress = adress;
        this.activities = new ArrayList<>();
    }

    public School(String name, Adress adress) {
        this.name = name;
        this.adress = adress;
        this.activities = new ArrayList<>();
    }

    public School(String name, Adress adress, List<FakeInternship> internships) {
        this.name = name;
        this.adress = adress;
        this.internships = internships;
        this.activities = new ArrayList<>();
    }

    public School(String name, Adress adress, List<FakeInternship> internships, List<Student> students) {
        this.name = name;
        this.adress = adress;
        this.internships = internships;
        this.activities = new ArrayList<>();
        this.students = students;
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

    public void addStudent(Student student) {
        if (!this.students.contains(student)) {
            this.students.add(student);
        }
    }

    public void addInternship(FakeInternship internship) {
        if (!this.internships.contains(internship)) {
            this.internships.add(internship);
        }
    }

    public int countInternships() {
        return this.internships.size();
    }

    public void removeInternship(FakeInternship internship) {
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

    public List<FakeInternship> getInternships() {
        return internships;
    }

    public List<Student> getStudents() {
        return students;
    }

    public List<Activity> getActivities() {
        return activities;
    }

    @Override
    public String toString() {
        return "School{" +
                "id=" + id +
                '}';
    }
}
