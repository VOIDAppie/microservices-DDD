package nl.hu.inno.hulp.monoliet.schoolactivities.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
public class Activity {

    @Id
    @GeneratedValue
    private Long id;

    private Long schoolId;

    private Long studentId;

    private LocalDate date;

    private LocalTime time;

    private String typeOfAction;

    public Activity(Long schoolId, Long studentId, String typeOfAction) {
        this.schoolId = schoolId;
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

    public Long getSchoolId() {
        return schoolId;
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

    public String getTypeOfAction() {
        return typeOfAction;
    }
}
