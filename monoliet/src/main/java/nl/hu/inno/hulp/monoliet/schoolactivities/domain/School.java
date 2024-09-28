package nl.hu.inno.hulp.monoliet.schoolactivities.domain;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Vacancy;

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
    private List<Vacancy> vacancies = new ArrayList<>();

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

    public School(String name, Adress adress, List<Vacancy> vacancies) {
        this.name = name;
        this.adress = adress;
        this.vacancies = vacancies;
        this.activities = new ArrayList<>();
    }

    public School(String name, Adress adress, List<Vacancy> vacancies, List<Student> students) {
        this.name = name;
        this.adress = adress;
        this.vacancies = vacancies;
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

    public void addInternship(Vacancy internship) {
        if (!this.vacancies.contains(internship)) {
            this.vacancies.add(internship);
        }
    }

    public int countInternships() {
        return this.vacancies.size();
    }

    public void removeInternship(Vacancy internship) {
        this.vacancies.remove(internship);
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

    public List<Vacancy> getStages() {
        return vacancies;
    }

    public List<Student> getStudents() {
        return students;
    }

    public List<Activity> getActivities() {
        return activities;
    }
}
