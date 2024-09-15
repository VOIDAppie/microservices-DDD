package nl.hu.inno.hulp.monoliet.internship_aprovement_proces.application;

import jakarta.persistence.EntityNotFoundException;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.application.request.ApprovalRequest;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.application.request.ProposalRequest;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.application.request.SignatureRequest;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.application.response.ProposalResponse;

import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.data.CommitteeMemberRepository;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.data.InternRepository;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.data.ProposalFormRepository;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.data.ProposalRepository;
import nl.hu.inno.hulp.monoliet.schoolactivities.application.ActivityService;
import nl.hu.inno.hulp.monoliet.schoolactivities.data.StudentRepository;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.data.*;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.*;
//import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Student;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Student;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ProposalService {
    private final ProposalRepository proposalRepository;
    private final  StudentRepository studentRepository;
    private final CommitteeMemberRepository committeeMemberRepository;
    private final ProposalFormRepository proposalFormRepository;
    private final ClientRepository clientRepository;
    private final ActivityService activityService;
    private final InternRepository internRepository;

    public ProposalService(ProposalRepository proposalRepository, StudentRepository studentRepository, CommitteeMemberRepository committeeMemberRepository, ProposalFormRepository proposalFormRepository, ActivityService activityService, InternRepository internRepository, ClientRepository clientRepository) {

        this.proposalRepository = proposalRepository;
        this.studentRepository = studentRepository;
        this.committeeMemberRepository = committeeMemberRepository;
        this.proposalFormRepository = proposalFormRepository;
        this.activityService = activityService;
        this.internRepository = internRepository;
        this.clientRepository = clientRepository;
    }

    //submitting a proposal
    public ProposalResponse submitProposal(ProposalRequest proposalRequest) {
        Intern intern = internRepository.findById(proposalRequest.studentId())
                .orElseThrow(() -> new EntityNotFoundException("Intern not found"));

        String action = "Sumbit_proposal";
        activityService.createActivity(proposalRequest.studentId(),action);

        Proposal proposal = new Proposal(proposalRequest.title(), proposalRequest.description(), intern);
        Proposal savedProposal = proposalRepository.save(proposal);
        return mapToProposalResponse(savedProposal);
    }
    // approving a proposal, done with the committee-member
    //todo adding a logger for who approved the proposal
    public ProposalResponse approveProposal(Long proposalId, ApprovalRequest approvalRequest) {
        Proposal proposal = proposalRepository.findById(proposalId)
                .orElseThrow(() -> new EntityNotFoundException("Proposal not found"));

        String action = "Aprove_proposal";
        activityService.createActivity(proposal.getStudent().getId(),action);

        CommitteeMember commiteeMember = committeeMemberRepository.findById(approvalRequest.committeeMemberId())

                .orElseThrow(() -> new EntityNotFoundException("CommiteeMember not found"));
        proposal.approve(committeeMember);
        proposalRepository.save(proposal);
        return mapToProposalResponse(proposal);
    }

    //signing a proposal, done with all 3 parties
    public ProposalResponse signProposal(Long proposalId, SignatureRequest signatureRequest) {
        Proposal proposal = proposalRepository.findById(proposalId)
                .orElseThrow(() -> new EntityNotFoundException("Proposal not found"));
        //https://www.w3schools.com/java/java_switch.asp tutorial for switch cases since if statements would be too cumbersome to read
        switch (signatureRequest.signerType()) {
            case "STUDENT":
                proposal.signedByStudent();
                break;
            case "COMMITTEE":
                proposal.signedByCommittee();
                break;
            case "CLIENT":
                // Fetch the client based on the ID provided in the signatureRequest
                Client client = clientRepository.findById(signatureRequest.signerId())
                        .orElseThrow(() -> new EntityNotFoundException("Client not found"));
                proposal.signedByClient(client); // Pass the client object
                break;
            default:
                throw new IllegalArgumentException("Signature Type not supported");
        }

        String action = "Sign_proposal";
        activityService.createActivity(proposal.getStudent().getId(),action);

        proposalRepository.save(proposal);
        return mapToProposalResponse(proposal);
    }

    public List<ProposalForm> getAllProposalLogs() {
        return proposalFormRepository.findAll();
    }

    //https://medium.com/@issa.khodadadi88/creating-custom-annotations-for-logging-in-spring-boot-b5d5bfbfc17b
    // tutorial for creating a logger.
        private void approvementLogger(Proposal proposal, String chosenOutcome, String performedBy) {
        ProposalForm logger = new ProposalForm(proposal.getId(), chosenOutcome, performedBy, LocalDateTime.now());
        proposalFormRepository.save(logger);
    }
    private ProposalResponse mapToProposalResponse(Proposal proposal) {
        return new ProposalResponse(
                proposal.getId(),
                proposal.getTitle(),
                proposal.getDescription(),
                proposal.getStatus().name(),
                proposal.getIntern().getName(),
                proposal.getCommitteeMember() != null ? proposal.getCommitteeMember().getName() : null,
                proposal.getClient() != null ? proposal.getClient().getName() :null
        );
    }

}
