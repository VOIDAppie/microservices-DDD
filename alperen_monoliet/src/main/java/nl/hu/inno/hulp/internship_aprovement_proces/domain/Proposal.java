package nl.hu.inno.hulp.internship_aprovement_proces.domain;

import jakarta.persistence.*;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities.FakeStudent;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities.FakeVacancy;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.proposal_enumeration.ProposalStatus;

import java.time.LocalDateTime;

@Entity
public class Proposal {
    @Id
    @GeneratedValue
    private Long id;
    private String title;
    private String description;

    @Enumerated(EnumType.STRING)
    private ProposalStatus status;

    @AttributeOverrides({
            @AttributeOverride(name = "id", column = @Column(name = "student_id", insertable = false, updatable = false)),
            @AttributeOverride(name = "name", column = @Column(name = "student_name")),
            @AttributeOverride(name = "email", column = @Column(name = "student_email"))
    })
    @Embedded
    private FakeStudent intern;

    @ManyToOne
    private CommitteeMember committeeMember;

    @ManyToOne
    private Client client;

    @AttributeOverrides({
            @AttributeOverride(name = "id", column = @Column(name = "vacancy_id", insertable = false, updatable = false)),
            @AttributeOverride(name = "title", column = @Column(name = "vacancy_title"))
    })
    @Embedded
    private FakeVacancy vacancy;

    private LocalDateTime studentSignedDate;
    private LocalDateTime clientSignedDate;
    private LocalDateTime committeeSignedDate;

    protected Proposal() {}

    public Proposal(String title, String description, FakeStudent intern, FakeVacancy vacancy) {
        this.title = title;
        this.description = description;
        this.status = ProposalStatus.SUBMITTED;
        this.intern = intern;
        this.vacancy = vacancy;
    }
    // goedkeuren van de proposal
    public void approve(CommitteeMember committeeMember) {
        if (this.status != ProposalStatus.SUBMITTED) {
            throw new IllegalStateException("Proposal must be SUBMITTED to be approved");
        }
        this.status = ProposalStatus.APPROVED;
        this.committeeMember = committeeMember; //toevoegen welke committee-member het heeft approved
    }
    // afkeuren van proposal
    public void reject(CommitteeMember committeeMember) {
        if (this.status != ProposalStatus.SUBMITTED) {
            throw new IllegalStateException("Proposal must be SUBMITTED to be rejected");
        }
        this.status = ProposalStatus.REJECTED;
        this.committeeMember = committeeMember;
    }
    //ondertekenen van proposal INTERN
    public void signedByIntern() {
        if (this.status != ProposalStatus.APPROVED) {
            throw new IllegalStateException("Proposal must be APPROVED to be signed");
        }
        this.studentSignedDate = LocalDateTime.now();
        this.status = ProposalStatus.SIGNED_BY_INTERN;
    }
    //ondertekenen van proposal CLIENT
    public void signedByClient(Client client) {
        if (this.status != ProposalStatus.SIGNED_BY_INTERN) {
            throw new IllegalStateException("Proposal must be signed by intern first!");
        }
        this.clientSignedDate = LocalDateTime.now();
        this.client = client;
        this.status = ProposalStatus.SIGNED_BY_CLIENT;
    }
    //ondetekenen van proposal Committee
    public void signedByCommittee() {
        if (this.status != ProposalStatus.SIGNED_BY_CLIENT) {
            throw new IllegalStateException("Proposal must be signed by client first!");
        }
        this.committeeSignedDate = LocalDateTime.now();
        this.status = ProposalStatus.SIGNED_BY_COMMITTEE_MEMBER;
    }

    public void finalizeProposal() {
        if (this.status != ProposalStatus.SIGNED_BY_COMMITTEE_MEMBER) {
            throw new IllegalStateException("Proposal must be signed by the committee member to be finalized!");
        }
        this.status = ProposalStatus.FINALIZED;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public ProposalStatus getStatus() {
        return status;
    }

    public FakeStudent getIntern() {
        return intern;
    }

    public CommitteeMember getCommitteeMember() {
        return committeeMember;
    }

    public FakeVacancy getVacancy() {
        return vacancy;
    }

    public Client getClient() {
        return client;
    }

    public LocalDateTime getStudentSignedDate() {
        return studentSignedDate;
    }

    public LocalDateTime getClientSignedDate() {
        return clientSignedDate;
    }

    public LocalDateTime getCommitteeSignedDate() {
        return committeeSignedDate;
    }

    @Override
    public String toString() {
        return "Proposal{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", status=" + status +
                ", intern=" + intern +
                ", committeeMember=" + committeeMember +
                ", client=" + client +
                ", studentSignedDate=" + studentSignedDate +
                ", clientSignedDate=" + clientSignedDate +
                ", committeeSignedDate=" + committeeSignedDate +
                '}';
    }


}
