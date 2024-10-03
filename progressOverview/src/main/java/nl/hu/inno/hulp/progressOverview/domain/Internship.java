package nl.hu.inno.hulp.progressOverview.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Internship {
    final @Id Long internshipId;

    final Long internId;

    protected Internship(){
        this.internshipId = 0L;
        this.internId = 0L;
    }

    public Internship(Long internshipId, Long internId) {
        this.internshipId = internshipId;
        this.internId = internId;
    }

    public Long getInternshipId() {
        return internshipId;
    }

    public Long getInternId() {
        return internId;
    }

}
