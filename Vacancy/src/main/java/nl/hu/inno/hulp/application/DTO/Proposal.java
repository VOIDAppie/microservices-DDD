package nl.hu.inno.hulp.application.DTO;

public class Proposal {

    private Long studentId;

    private String description;

    private ProposalStatus status;

    public Proposal(Long studentId, String description, ProposalStatus status) {
        this.studentId = studentId;
        this.description = description;
        this.status = status;
    }

    public Long getStudentId() {
        return studentId;
    }

    public String getDescription() {
        return description;
    }

    public ProposalStatus getStatus() {
        return status;
    }
}
