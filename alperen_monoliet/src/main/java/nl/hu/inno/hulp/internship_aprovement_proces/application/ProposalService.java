package nl.hu.inno.hulp.internship_aprovement_proces.application;

import nl.hu.inno.hulp.internship_aprovement_proces.application.request.ApprovalRequest;
import nl.hu.inno.hulp.internship_aprovement_proces.application.request.ProposalRequest;
import nl.hu.inno.hulp.internship_aprovement_proces.application.request.SignatureRequest;
import nl.hu.inno.hulp.internship_aprovement_proces.application.response.ProposalResponse;
import nl.hu.inno.hulp.internship_aprovement_proces.data.ClientRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.data.CommitteeMemberRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.data.ProposalFormRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.data.ProposalRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.data.external_repositories.ActivityServiceRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.data.external_repositories.InternshipServiceRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.data.restcalls.RestActivityRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.data.restcalls.RestInternshipRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.data.external_repositories.StudentRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.*;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.exception.*;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.external_entities.Student;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.external_entities.Vacancy;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ProposalService {
    private final ProposalRepository proposalRepository;
    private final StudentRepository studentRepository;
    private final CommitteeMemberRepository committeeMemberRepository;
    private final ProposalFormRepository proposalFormRepository;
    private final ClientRepository clientRepository;
    private final ActivityServiceRepository activityRepository;
    private final InternshipServiceRepository internshipServiceRepository;


    public ProposalService(ProposalRepository proposalRepository, StudentRepository studentRepository,
                           CommitteeMemberRepository committeeMemberRepository, ProposalFormRepository proposalFormRepository,
                           ClientRepository clientRepository, ActivityServiceRepository activityRepository,
                           InternshipServiceRepository internshipServiceRepository) {

        this.proposalRepository = proposalRepository;
        this.studentRepository = studentRepository;
        this.committeeMemberRepository = committeeMemberRepository;
        this.proposalFormRepository = proposalFormRepository;
        this.activityRepository = activityRepository;
        this.clientRepository = clientRepository;
        this.internshipServiceRepository = internshipServiceRepository;
    }

    //submitting a proposal
    public ProposalResponse submitProposal(ProposalRequest proposalRequest) {
        Long internshipId = proposalRequest.internshipId();
        System.out.println("service submit proposal: ID " + internshipId);
        Optional<Vacancy> optionalVacancy = internshipServiceRepository.getVacancyById(internshipId);
        if (optionalVacancy.isEmpty()) {
            throw new InternshipNotFoundException("Vacancy not found with ID: " + internshipId);
        }
        Student intern = studentRepository.findStudentById(proposalRequest.studentId())
                .orElseThrow(() -> new StudentNotFoundException("Intern not found"));


        String action = "Submit_proposal";
        activityRepository.createActivity(proposalRequest.studentId(),action);

        Vacancy vacancy = optionalVacancy.get();
        System.out.println("Vacancy: " + vacancy.getVacancy_id());
        Proposal proposal = new Proposal(proposalRequest.title(), proposalRequest.description(),intern, vacancy);
        Proposal savedProposal = proposalRepository.save(proposal);
//        System.out.println(mapToProposalResponse(savedProposal));
//        System.out.println(proposal);
//        System.out.println(vacancy);
        System.out.println(proposal.getVacancy().getVacancy_id());
        return mapToProposalResponse(savedProposal);
    }
    // approving a proposal, done with the committee-member
    public ProposalResponse approveProposal(Long proposalId, ApprovalRequest approvalRequest) {
        Proposal proposal = proposalRepository.findById(proposalId)
                .orElseThrow(() -> new ProposalNotFoundException("Proposal not found"));
        System.out.println("Intern in Proposal: " + proposal.getIntern());


        String action = "Approve_proposal";
        System.out.println("Student ID before sending to RestActivityRepository: " + proposal.getIntern().getId());
        activityRepository.createActivity(proposal.getIntern().getId(),action);

        CommitteeMember committeeMember = committeeMemberRepository.findById(approvalRequest.committeeMemberId())

                .orElseThrow(() -> new CommitteeMemberNotFoundException("CommiteeMember not found"));
        proposal.approve(committeeMember);
        approvementLogger(proposal, "Approved", committeeMember.getName());
        proposalRepository.save(proposal);
        return mapToProposalResponse(proposal);
    }

    //signing a proposal, done with all 3 parties
    public ProposalResponse signProposal(Long proposalId, SignatureRequest signatureRequest) {
        Proposal proposal = proposalRepository.findById(proposalId)
                .orElseThrow(() -> new ProposalNotFoundException("Proposal not found"));
        //https://www.w3schools.com/java/java_switch.asp tutorial for switch cases since if statements would be too cumbersome to read
        switch (signatureRequest.signerType()) {
            case "INTERN":
                proposal.signedByIntern();
                break;
            case "COMMITTEE":
                proposal.signedByCommittee();
                break;
            case "CLIENT":
                // Fetch the client based on the ID provided in the signatureRequest
                Client client = clientRepository.findById(signatureRequest.signerId())
                        .orElseThrow(() -> new ClientNotFoundException("Client not found"));
                proposal.signedByClient(client); // Pass the client object
                break;
            default:
                throw new IllegalArgumentException("Signature Type not supported");
        }

        String action = "Sign_proposal";
        activityRepository.createActivity(proposal.getIntern().getId(),action);
        proposalRepository.save(proposal);
        return mapToProposalResponse(proposal);
    }

    public List<ProposalForm> getAllProposalLogs() {
        return proposalFormRepository.findAll();
    }

    public List<ProposalResponse> getAllProposals() {
        // Fetch all proposals from the repository
        List<Proposal> proposals = proposalRepository.findAll();

        // alles mappen naar proposalresponse
        return proposals.stream()
                .map(this::mapToProposalResponse)
                .toList();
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
                proposal.getClient() != null ? proposal.getClient().getName() :null,
                proposal.getVacancy().getVacancy_id(),
                proposal.getVacancy().getVacancyTitle()

        );
    }

}