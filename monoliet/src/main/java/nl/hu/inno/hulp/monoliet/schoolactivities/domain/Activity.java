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


    private Long studentId;

    private LocalDate date;

    private LocalTime time;

    @Enumerated(EnumType.STRING)
    private ActivityType typeOfAction;


    public Activity(School school, Long studentId, ActivityType typeOfAction) {
        this.school = school;
        this.studentId = studentId;
        this.date = LocalDate.now();
        this.time = LocalTime.now();
        this.typeOfAction = typeOfAction;

    }

    protected Activity() {

    }

    public Long getId() {
        return id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }

    public ActivityType getTypeOfAction() {
        return typeOfAction;
    }
}
