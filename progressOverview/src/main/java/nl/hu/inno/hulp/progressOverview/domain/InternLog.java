package nl.hu.inno.hulp.progressOverview.domain;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

@Entity
public class InternLog {
    @Id
    @GeneratedValue
    private String  id;

    private LocalDate logDate;
    private String internLog;
    private Integer hoursSpent;

    public InternLog(LocalDate logDate, String internLog, Integer hoursSpent) {
        this.logDate = logDate;
        this.internLog = internLog;
        this.hoursSpent = hoursSpent;
        this.id = UUID.randomUUID().toString();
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

    public String  getId() {
        return id;
    }

    public void overwriteDate(LocalDate localDate) {
        if (localDate != null){
            this.logDate = localDate;
        }
    }

    public void overwriteHoursSpent(Integer hoursSpent) {
        if (hoursSpent != null) {
            this.hoursSpent = hoursSpent;
        }
    }

    public void overwriteLog(String internLog) {
        if (internLog != null) {
            this.internLog = internLog;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        InternLog internLog1 = (InternLog) o;
        return Objects.equals(logDate, internLog1.logDate) && Objects.equals(internLog, internLog1.internLog) && Objects.equals(hoursSpent, internLog1.hoursSpent);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(logDate);
        result = 31 * result + Objects.hashCode(internLog);
        result = 31 * result + Objects.hashCode(hoursSpent);
        return result;
    }
}
