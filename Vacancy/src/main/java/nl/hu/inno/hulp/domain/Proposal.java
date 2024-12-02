package nl.hu.inno.hulp.domain;

public class Proposal {

    private String vacancyId;

    private String studentName;

    private String description;

    private ProposalStatus status;

    public Proposal(String vacancyId, String studentName, String description, ProposalStatus status) {
        this.vacancyId = vacancyId;
        this.studentName = studentName;
        this.description = description;
        this.status = status;
    }

    public String getVacancyId() {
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
