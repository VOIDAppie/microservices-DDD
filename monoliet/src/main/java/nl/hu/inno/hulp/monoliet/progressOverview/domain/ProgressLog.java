package nl.hu.inno.hulp.monoliet.progressOverview.domain;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import nl.hu.inno.hulp.monoliet.progressOverview.domain.dto.InternshipId;

import java.time.LocalDate;

@Entity
public class ProgressLog {
    @Id
    @GeneratedValue
    private Long id;

    @Embedded
    private InternshipId internshipId;

    private LocalDate logDate;
    private String internLog;
    private Integer hoursSpent;

    public ProgressLog(InternshipId internshipId, LocalDate logDate, String internLog, Integer hoursSpent) {
        this.internshipId = internshipId;
        this.logDate = logDate;
        this.internLog = internLog;
        this.hoursSpent = hoursSpent;
    }

    protected ProgressLog() {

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

    public InternshipId getInternshipId() {
        return internshipId;
    }
}
