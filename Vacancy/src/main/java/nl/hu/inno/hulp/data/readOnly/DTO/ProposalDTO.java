package nl.hu.inno.hulp.data.readOnly.DTO;

public class ProposalDTO {
    private Long proposalId;
    private String title;
    private String description;
    private String status;
    private String studentName;
    private String committeeMemberName;
    private String clientName;
    private Long vacancyId;

    public ProposalDTO(Long proposalId, String title, String description,
                       String status, String studentName, String committeeMemberName,
                       String clientName, Long vacancyId) {
        this.proposalId = proposalId;
        this.title = title;
        this.description = description;
        this.status = status;
        this.studentName = studentName;
        this.committeeMemberName = committeeMemberName;
        this.clientName = clientName;
        this.vacancyId = vacancyId;
    }

    public Long getProposalId() {
        return proposalId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getCommitteeMemberName() {
        return committeeMemberName;
    }

    public String getClientName() {
        return clientName;
    }

    public Long getVacancyId() {
        return vacancyId;
    }
}

