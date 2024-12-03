package nl.hu.inno.hulp.schoolactivities.domain;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document
public class School {

    @Id
    @GeneratedValue
    private String id;
    private String name;
    private Adress adress;
    private List<Student> students;
    private List<Activity> activities;

    public School(String name, Adress adress) {
        this.name = name;
        this.adress = adress;
        this.activities = new ArrayList<>();
        this.students = new ArrayList<>();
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

    public void addActivity(Activity activity) {
        if (!this.activities.contains(activity)) {
            this.activities.add(activity);
        }
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Adress getAdress() {
        return adress;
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
