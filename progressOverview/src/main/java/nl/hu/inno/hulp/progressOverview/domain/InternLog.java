package nl.hu.inno.hulp.progressOverview.domain;

import jakarta.persistence.*;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;

import java.time.LocalDate;

@Entity
public class InternLog {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    @Cascade(CascadeType.PERSIST)
    private Internship internship;//TODO : reverse responsibility to Internship

    private LocalDate logDate;
    private String internLog;
    private Integer hoursSpent;

    public InternLog(Internship internship, LocalDate logDate, String internLog, Integer hoursSpent) {
        this.internship = internship;
        this.logDate = logDate;
        this.internLog = internLog;
        this.hoursSpent = hoursSpent;
    }

    protected InternLog() {

    }

    public void updateLog(String newLog) {
        if (newLog != null && !newLog.isEmpty()) {
            this.internLog = newLog;
        }
    }

    public void updateHours(Integer updatedHours) {
        if (updatedHours != null) {
            this.hoursSpent = updatedHours;
        }
    }

    public LocalDate getLogDate() {
        return logDate;
    }

    public String getInternLog() {
        return internLog;
    }

    public Integer getHoursSpent() {
        return hoursSpent;
    }

    public Long getId() {
        return id;
    }

    public void overwriteDate(LocalDate localDate) {
        this.logDate = localDate;
    }

    public void overwriteHoursSpent(Integer hoursSpent) {
        this.hoursSpent = hoursSpent;
    }

    public void overwriteLog(String internLog) {
        this.internLog = internLog;
    }

    public Internship getInternshipId() {
        return internship;
    }
}
