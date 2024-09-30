package nl.hu.inno.hulp.application.DTO;

public class Proposal {

    private Long student_id;

    private String description;

    private ProposalStatus proposalStatus;

    public Proposal(Long student_id, String description, ProposalStatus proposalStatus) {
        this.student_id = student_id;
        this.description = description;
        this.proposalStatus = proposalStatus;
    }

    public Long getStudent_id() {
        return student_id;
    }

    public String getDescription() {
        return description;
    }

    public ProposalStatus getStatus() {
        return proposalStatus;
    }
}
