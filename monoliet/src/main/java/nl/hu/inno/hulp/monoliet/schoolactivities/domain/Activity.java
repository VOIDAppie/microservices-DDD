package nl.hu.inno.hulp.monoliet.schoolactivities.domain;

import jakarta.persistence.*;
import nl.hu.inno.hulp.monoliet.schoolactivities.activity_types_enumeration.ActivityType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

// Toont alleen activiteit met typeOfAction (Wat is er gebeurd) maar niet perse door wie de actie is gedaan. Laat alleen zien dat het de Student betreft

@Entity
public class Activity {

    @Id
    @GeneratedValue
    private Long id;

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
