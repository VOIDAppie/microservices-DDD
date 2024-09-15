package nl.hu.inno.hulp.monoliet.schoolactivities.domain;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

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

    @OneToMany(cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<StudentSchoolActivities> studentSchoolActivities = new ArrayList<>();

    @OneToOne(cascade = CascadeType.ALL)
    private SchoolActivity schoolActivity;

    public School(Long id, String name, Adress adress) {
        this.id = id;
        this.name = name;
        this.adress = adress;
        this.schoolActivity = new SchoolActivity();
    }

    public School(String name, Adress adress) {
        this.name = name;
        this.adress = adress;
        this.schoolActivity = new SchoolActivity();
    }

    public School(String name, Adress adress, List<Internship> internships) {
        this.name = name;
        this.adress = adress;
        this.internships = internships;
        this.schoolActivity = new SchoolActivity();
    }

    public School(String name, Adress adress, List<Internship> internships, List<StudentSchoolActivities> studentSchoolActivities) {
        this.name = name;
        this.adress = adress;
        this.internships = internships;
        this.schoolActivity = new SchoolActivity();
        this.studentSchoolActivities = studentSchoolActivities;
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

    public void addStudent(StudentSchoolActivities studentSchoolActivities) {
        if (!this.studentSchoolActivities.contains(studentSchoolActivities)) {
            this.studentSchoolActivities.add(studentSchoolActivities);
        }
    }

    public void addInternship(Internship internship) {
        if (!this.internships.contains(internship)) {
            this.internships.add(internship);
        }
    }

    public void registerActivity(Long studentId, String typeOfAction) {
        Activity activity = new Activity(this.id, studentId, typeOfAction);
        this.schoolActivity.addSchoolActivity(activity);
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

    public List<StudentSchoolActivities> getStudents() {
        return studentSchoolActivities;
    }

    public SchoolActivity getSchoolActivity() {
        return schoolActivity;
    }
}
