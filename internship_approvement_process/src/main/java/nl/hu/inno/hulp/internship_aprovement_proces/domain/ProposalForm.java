package nl.hu.inno.hulp.internship_aprovement_proces.domain;

import jakarta.persistence.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document
public class ProposalForm {
    @Id
    private String id;
    private String  proposalId;
    private String chosenOutcome;
    private String performedBy;
    private LocalDateTime timestamp;

    protected ProposalForm() {}

    public ProposalForm(String proposalId, String chosenOutcome, String performedBy, LocalDateTime timestamp) {
        this.proposalId = proposalId;
        this.chosenOutcome = chosenOutcome;
        this.performedBy = performedBy;
        this.timestamp = timestamp;
    }

    public ProposalForm(String id, String proposalId, String chosenOutcome, String performedBy, LocalDateTime timestamp) {
        this.id = id;
        this.proposalId = proposalId;
        this.chosenOutcome = chosenOutcome;
        this.performedBy = performedBy;
        this.timestamp = timestamp;
    }

    public String getId() {
        return id;
    }

    public String  getProposalId() {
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
