package nl.hu.inno.hulp.application.DTO;

public class Proposal {

    private Long vacancyId;

    private String studentName;

    private String description;

    private ProposalStatus status;

    public Proposal(Long vacancyId, String studentName, String description, ProposalStatus status) {
        this.vacancyId = vacancyId;
        this.studentName = studentName;
        this.description = description;
        this.status = status;
    }

    public Long getVacancyId() {
        return vacancyId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDescription() {
        return description;
    }

    public ProposalStatus getStatus() {
        return status;
    }
}
