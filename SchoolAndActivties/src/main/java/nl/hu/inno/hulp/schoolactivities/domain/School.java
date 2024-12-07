package nl.hu.inno.hulp.schoolactivities.domain;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import nl.hu.inno.hulp.schoolactivities.domain.valueObjects.Adress;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

import java.util.ArrayList;
import java.util.List;

@Document
public class School {

    @Id
    private String id;
    private String name;
    private Adress adress;
    @DocumentReference
    private List<Student> students = new ArrayList<>();
    @DocumentReference
    private List<Activity> activities = new ArrayList<>();

    public School(String name, Adress adress) {
        this.name = name;
        this.adress = adress;
    }

    public School(String id, String name, Adress adress) {
        this.id = id;
        this.name = name;
        this.adress = adress;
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
