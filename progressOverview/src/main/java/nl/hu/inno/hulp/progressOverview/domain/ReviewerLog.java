package nl.hu.inno.hulp.progressOverview.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.time.LocalDate;
import java.util.Objects;

@Entity
public class ReviewerLog {
    @Id
    @GeneratedValue
    private Long id;

    private Long reviewerID;

    private LocalDate reviewDate;
    private ProgressStatus progressStatus;
    private String reviewDescription;

    @ManyToOne
    private InternLog internLog = null;

    public ReviewerLog(Long reviewerID, LocalDate reviewDate, ProgressStatus progressStatus, String reviewDescription, InternLog internLog) {
        this.reviewerID = reviewerID;
        this.reviewDate = reviewDate;
        this.progressStatus = progressStatus;
        this.reviewDescription = reviewDescription;
        this.internLog = internLog;
    }

    public ReviewerLog(Long reviewerID, LocalDate reviewDate, ProgressStatus progressStatus, String reviewDescription) {
        this.reviewerID = reviewerID;
        this.reviewDate = reviewDate;
        this.progressStatus = progressStatus;
        this.reviewDescription = reviewDescription;
    }

    protected ReviewerLog() {

    }

    public Long getId() {
        return id;
    }

    public Long getReviewerID() {
        return reviewerID;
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

    public InternLog getInternLog() {
        return internLog;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        ReviewerLog that = (ReviewerLog) o;
        return Objects.equals(reviewerID, that.reviewerID) && Objects.equals(reviewDate, that.reviewDate) && progressStatus == that.progressStatus && Objects.equals(reviewDescription, that.reviewDescription) && Objects.equals(internLog, that.internLog);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(reviewerID);
        result = 31 * result + Objects.hashCode(reviewDate);
        result = 31 * result + Objects.hashCode(progressStatus);
        result = 31 * result + Objects.hashCode(reviewDescription);
        result = 31 * result + Objects.hashCode(internLog);
        return result;
    }
}
