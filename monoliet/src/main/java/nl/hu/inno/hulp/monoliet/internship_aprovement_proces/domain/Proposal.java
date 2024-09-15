package nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain;

import jakarta.persistence.*;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.proposal_enumeration.ProposalStatus;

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

    @ManyToOne
    private StudentInternshipApprovalProcess studentInternshipApprovalProcess;

    @ManyToOne
    private CommiteeMember commiteeMember;

    @ManyToOne
    private Client client;

    private LocalDateTime studentSignedDate;
    private LocalDateTime clientSignedDate;
    private LocalDateTime committeeSignedDate;

    protected Proposal() {}

    public Proposal(String title, String description, StudentInternshipApprovalProcess studentInternshipApprovalProcess) {
        this.title = title;
        this.description = description;
        this.status = ProposalStatus.SUBMITTED;
        this.studentInternshipApprovalProcess = studentInternshipApprovalProcess;
    }
    // goedkeuren van de proposal
    public void approve(CommiteeMember commiteeMember) {
        if (this.status != ProposalStatus.SUBMITTED) {
            throw new IllegalStateException("Proposal must be SUBMITTED to be approved");
        }
        this.status = ProposalStatus.APPROVED;
        this.commiteeMember = commiteeMember; //toevoegen welke committee-member het heeft approved
    }
    // afkeuren van proposal
    public void reject(CommiteeMember commiteeMember) {
        if (this.status != ProposalStatus.SUBMITTED) {
            throw new IllegalStateException("Proposal must be SUBMITTED to be rejected");
        }
        this.status = ProposalStatus.REJECTED;
        this.commiteeMember = commiteeMember;
    }
    //ondertekenen van proposal STUDENT
    public void signedByStudent() {
        if (this.status != ProposalStatus.APPROVED) {
            throw new IllegalStateException("Proposal must be APPROVED to be signed");
        }
        this.studentSignedDate = LocalDateTime.now();
        this.status = ProposalStatus.SIGNED_BY_STUDENT;
    }
    //ondertekenen van proposal CLIENT
    public void signedByClient(Client client) {
        if (this.status != ProposalStatus.SIGNED_BY_CLIENT) {
            throw new IllegalStateException("Proposal must be signed by student first!");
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

    public StudentInternshipApprovalProcess getStudent() {
        return studentInternshipApprovalProcess;
    }

    public CommiteeMember getCommiteeMember() {
        return commiteeMember;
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
}
