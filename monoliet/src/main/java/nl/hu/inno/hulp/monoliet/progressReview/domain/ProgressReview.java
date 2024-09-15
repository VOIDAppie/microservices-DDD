package nl.hu.inno.hulp.monoliet.progressReview.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class ProgressReview {
    @Id
    @GeneratedValue
    private Long id;

    private Long reviewerID;

    private Long internId;
    private Long internship;

    private LocalDate reviewDate;
    private ProgressStatus progressStatus;
    private String reviewDescription;

    private Long ProgressLog = null;

    public ProgressReview(Long reviewerID, Long internId, Long internship, LocalDate reviewDate, ProgressStatus progressStatus, String reviewDescription, Long progressLog) {
        this.reviewerID = reviewerID;
        this.internId = internId;
        this.internship = internship;
        this.reviewDate = reviewDate;
        this.progressStatus = progressStatus;
        this.reviewDescription = reviewDescription;
        ProgressLog = progressLog;
    }

    public ProgressReview(Long reviewerID, Long internId, Long internship, LocalDate reviewDate, ProgressStatus progressStatus, String reviewDescription) {
        this.reviewerID = reviewerID;
        this.internId = internId;
        this.internship = internship;
        this.reviewDate = reviewDate;
        this.progressStatus = progressStatus;
        this.reviewDescription = reviewDescription;
    }

    protected ProgressReview() {

    }

    public Long getId() {
        return id;
    }

    public Long getReviewerID() {
        return reviewerID;
    }

    public Long getInternId() {
        return internId;
    }

    public Long getInternship() {
        return internship;
    }

    public LocalDate getReviewDate() {
        return reviewDate;
    }

    public ProgressStatus getProgressStatus() {
        return progressStatus;
    }

    public String getReviewDescription() {
        return reviewDescription;
    }

    public Long getProgressLog() {
        return ProgressLog;
    }
}
