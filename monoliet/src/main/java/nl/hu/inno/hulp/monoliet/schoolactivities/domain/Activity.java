package nl.hu.inno.hulp.monoliet.schoolactivities.domain;

import jakarta.persistence.*;
import nl.hu.inno.hulp.monoliet.schoolactivities.activity_types_enumeration.ActivityType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
public class Activity {

    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private School school;


    @ManyToOne
    private Student student;

    private LocalDate date;

    private LocalTime time;

//    @Enumerated(EnumType.STRING)
    private String typeOfAction;


    public Activity(Student student, String typeOfAction) {
        this.student = student;
        this.date = LocalDate.now();
        this.time = LocalTime.now();
        this.typeOfAction = typeOfAction;

    }

    protected Activity() {

    }

    public Long getId() {
        return id;
    }

    public School getSchool() {
        return school;
    }

    public Student getStudent() {
        return student;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }

    public String getTypeOfAction() {
        return typeOfAction;
    }
}
