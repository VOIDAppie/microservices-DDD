package nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class ProposalForm {
    @Id
    @GeneratedValue
    private Long id;
    private Long proposalId;
    private String chosenOutcome;
    private String performedBy;
    private LocalDateTime timestamp;

    protected ProposalForm() {}

    public ProposalForm(Long proposalId, String chosenOutcome, String performedBy, LocalDateTime timestamp) {
        this.proposalId = proposalId;
        this.chosenOutcome = chosenOutcome;
        this.performedBy = performedBy;
        this.timestamp = timestamp;
    }

    public Long getId() {
        return id;
    }

    public Long getProposalId() {
        return proposalId;
    }

    public String getChosenOutcome() {
        return chosenOutcome;
    }

    public String getPerformedBy() {
        return performedBy;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
