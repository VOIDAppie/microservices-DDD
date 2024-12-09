package nl.hu.inno.hulp.internship_aprovement_proces.domain;

import jakarta.persistence.*;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.external_entities.Student;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.external_entities.Vacancy;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.proposal_enumeration.ProposalStatus;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;
import java.util.UUID;

@Document
public class Proposal {
    @Id
    private String id;
    private String title;
    private String description;

    @Field
    private ProposalStatus status;

    private Student student;

    @ManyToOne
    private CommitteeMember committeeMember;

    @ManyToOne
    private Client client;

    @Embedded
    private Vacancy vacancy;

    private LocalDateTime studentSignedDate;
    private LocalDateTime clientSignedDate;
    private LocalDateTime committeeSignedDate;

    protected Proposal() {}

    @Transient // Prop is proposal
    private static final String ID_PREFIX = "PROP-";

    public Proposal(String id, String title, String description, Student student, Vacancy vacancy) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = ProposalStatus.SUBMITTED;
        this.student = student;
        this.vacancy = vacancy;
    }

    public Proposal(String title, String description, Student student, Vacancy vacancy) {
        this.id = generateId();
        this.title = title;
        this.description = description;
        this.status = ProposalStatus.SUBMITTED;
        this.student = student;
        this.vacancy = vacancy;
    }
    //eigen Id genereren die 8 characters lang is, begint met PROP-, gevonden dat het mogelijk is op:Baeldung: Spring Data MongoDB Custom ID Generation
    private String generateId() {
        return ID_PREFIX + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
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

    public String getId() {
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

    public Student getStudent() {
        return student;
    }

    public CommitteeMember getCommitteeMember() {
        return committeeMember;
    }

    public Vacancy getVacancy() {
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
                ", intern=" + student +
                ", committeeMember=" + committeeMember +
                ", client=" + client +
                ", studentSignedDate=" + studentSignedDate +
                ", clientSignedDate=" + clientSignedDate +
                ", committeeSignedDate=" + committeeSignedDate +
                '}';
    }


}
