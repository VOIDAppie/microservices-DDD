package nl.hu.inno.hulp.internship_aprovement_proces.application;

import nl.hu.inno.hulp.internship_aprovement_proces.application.publisher.ProposalPublisher;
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
import nl.hu.inno.hulp.internship_aprovement_proces.data.external_repositories.StudentRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.*;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.exception.*;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.external_entities.Student;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.external_entities.Vacancy;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.proposal_value_object.ProposalDescription;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.proposal_value_object.ProposalTitle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ProposalService {
    private static final Logger logger = LoggerFactory.getLogger(ProposalService.class);

    private final ProposalRepository proposalRepository;
    private final StudentRepository studentRepository;
    private final CommitteeMemberRepository committeeMemberRepository;
    private final ProposalFormRepository proposalFormRepository;
    private final ClientRepository clientRepository;
    private final ActivityServiceRepository activityRepository;
    private final InternshipServiceRepository internshipServiceRepository;

    public static final String ACTION_SUBMIT_PROPOSAL = "Submit_proposal";
    public static final String ACTION_APPROVE_PROPOSAL = "Approve_proposal";
    public static final String ACTION_SIGN_PROPOSAL = "Sign_proposal";

    private final ProposalPublisher proposalPublisher;

    public ProposalService(ProposalPublisher proposalPublisher, ProposalRepository proposalRepository, StudentRepository studentRepository,
                           CommitteeMemberRepository committeeMemberRepository, ProposalFormRepository proposalFormRepository,
                           ClientRepository clientRepository, ActivityServiceRepository activityRepository,
                           InternshipServiceRepository internshipServiceRepository) {
        this.proposalPublisher = proposalPublisher;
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
        String internshipId = proposalRequest.internshipId();
        logger.info("Service submit proposal: ID {}", internshipId);

        Optional<Vacancy> optionalVacancy = internshipServiceRepository.getVacancyById(internshipId);
        if (optionalVacancy.isEmpty()) {
            throw new InternshipNotFoundException("Vacancy not found with ID: " + internshipId);
        }

        Student intern = studentRepository.findStudentById(proposalRequest.studentId())
                .orElseThrow(() -> new StudentNotFoundException("Intern not found"));

        activityRepository.createActivity(proposalRequest.studentId(), ACTION_SUBMIT_PROPOSAL);

        Vacancy vacancy = optionalVacancy.get();
        logger.info("Vacancy: ID {}", vacancy.getVacancy_id());

        ProposalTitle title = new ProposalTitle(proposalRequest.title());
        ProposalDescription description = new ProposalDescription(proposalRequest.description());
        Proposal proposal = new Proposal(title, description, intern, vacancy);

        Proposal savedProposal = proposalRepository.save(proposal);
        logger.info("Proposal saved: ID {} for vacancy ID {}", proposal.getId(), proposal.getVacancy().getVacancy_id());

        ProposalResponse proposalResponse = mapToProposalResponse(savedProposal);
        // Publish the event
        proposalPublisher.publishSubmitProposal(proposalResponse);

        return proposalResponse;
    }

    // approving a proposal, done with the committee-member
    public ProposalResponse approveProposal(String proposalId, ApprovalRequest approvalRequest) {
        Proposal proposal = proposalRepository.findById(proposalId)
                .orElseThrow(() -> new ProposalNotFoundException("Proposal not found"));

        logger.info("Student in Proposal: {}", proposal.getStudent());
        logger.info("Student ID before sending to RestActivityRepository: {}", proposal.getStudent().getId());

        activityRepository.createActivity(proposal.getStudent().getId(), ACTION_APPROVE_PROPOSAL);

        CommitteeMember committeeMember = committeeMemberRepository.findById(approvalRequest.committeeMemberId())
                .orElseThrow(() -> new CommitteeMemberNotFoundException("CommitteeMember not found"));

        proposal.approve(committeeMember);
        //save the approved proposal to proposalFormRepository
        approvementLogger(proposal, "Approved", committeeMember.getName());

        proposalRepository.save(proposal);
        logger.info("Proposal approved by Committee Member: ID {}, Name {}", committeeMember.getId(), committeeMember.getName());
        ProposalResponse proposalResponse = mapToProposalResponse(proposal);
        // Publish the event
        proposalPublisher.publishApproveProposal(proposalResponse);

        return proposalResponse;
    }

    public ProposalResponse rejectProposal(String proposalId, ApprovalRequest approvalRequest) {
        // Fetch the proposal from the repository
        logger.info("Fetching proposal with ID {}", proposalId);
        Proposal proposal = proposalRepository.findById(proposalId)
                .orElseThrow(() -> new ProposalNotFoundException("Proposal with ID " + proposalId + " not found."));

        logger.info("Fetching Committee Member with ID {}", approvalRequest.committeeMemberId());
        CommitteeMember committeeMember = committeeMemberRepository.findById(approvalRequest.committeeMemberId())
                .orElseThrow(() -> new CommitteeMemberNotFoundException("CommitteeMember not found"));

        // reject the proposal
        proposal.reject(committeeMember);

        proposalRepository.save(proposal);
        logger.info("Proposal rejected with: ID {}, Status {}", proposal.getId(), proposal.getStatus());

        approvementLogger(proposal, "Rejected", committeeMember.getName());

        logger.info("Rejection logged for proposal ID {}", proposal.getId());

        // save the updated proposal
        return mapToProposalResponse(proposal);
    }

    //signing a proposal, done with all 3 parties
    public ProposalResponse signProposal(String proposalId, SignatureRequest signatureRequest) {
        Proposal proposal = proposalRepository.findById(proposalId)
                .orElseThrow(() -> new ProposalNotFoundException("Proposal with ID" + proposalId + " not found."));

        switch (signatureRequest.signerType()) {
            case "INTERN":
                proposal.signedByIntern();
                logger.info("Proposal signed by Intern: ID {}", proposal.getId());
                break;
            case "COMMITTEE":
                proposal.signedByCommittee();
                logger.info("Proposal signed by Committee: ID {}", proposal.getId());
                break;
            case "CLIENT":
                Client client = clientRepository.findById(signatureRequest.signerId())
                        .orElseThrow(() -> new ClientNotFoundException("Client not found"));
                proposal.signedByClient(client);
                logger.info("Proposal signed by Client: ID {}, Name {}", client.getId(), client.getName());
                break;
            default:
                throw new IllegalArgumentException("Signature Type not supported");
        }

        activityRepository.createActivity(proposal.getStudent().getId(), ACTION_SIGN_PROPOSAL);
        proposalRepository.save(proposal);
        logger.info("Proposal signed successfully: ID {}", proposal.getId());

        ProposalResponse proposalResponse = mapToProposalResponse(proposal);
        // Publish the event
        proposalPublisher.publishSignProposal(proposalResponse);

        return proposalResponse;
    }

    public List<ProposalForm> getAllProposalLogs() {
        return proposalFormRepository.findAll();
    }

    public List<ProposalResponse> getAllProposals() {
        List<Proposal> proposals = proposalRepository.findAll();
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
                proposal.getTitle().getTitleValue(),
                proposal.getDescription().getDescriptionValue(),
                proposal.getStatus().name(),
                proposal.getStudent().getName(),
                proposal.getCommitteeMember() != null ? proposal.getCommitteeMember().getName() : null,
                proposal.getClient() != null ? proposal.getClient().getName() : null,
                proposal.getVacancy().getVacancy_id(),
                proposal.getVacancy().getVacancyTitle()
        );
    }
}
