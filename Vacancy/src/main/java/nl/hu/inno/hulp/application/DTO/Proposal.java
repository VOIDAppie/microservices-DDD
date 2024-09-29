package nl.hu.inno.hulp.application.DTO;

public class Proposal {

    private Long internId;

    private String description;

    private ProposalStatus proposalStatus;

    public Proposal(Long internId, String description, ProposalStatus proposalStatus) {
        this.internId = internId;
        this.description = description;
        this.proposalStatus = proposalStatus;
    }

    public Long getInternId() {
        return internId;
    }

    public String getDescription() {
        return description;
    }

    public ProposalStatus getStatus() {
        return proposalStatus;
    }
}
