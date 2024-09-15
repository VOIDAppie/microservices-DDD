package nl.hu.inno.hulp.monoliet.internship_aprovement_proces.application;

import jakarta.persistence.EntityNotFoundException;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.application.request.ApprovalRequest;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.application.request.ProposalRequest;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.application.response.ProposalResponse;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.data.CommitteeMemberRepository;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.data.ProposalFormRepository;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.data.ProposalRepository;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.data.StudentRepository;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.CommiteeMember;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.Proposal;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProposalService {
    private final ProposalRepository proposalRepository;
    private final  StudentRepository studentRepository;
    private final CommitteeMemberRepository committeeMemberRepository;
    private final ProposalFormRepository proposalFormRepository;

    public ProposalService(ProposalRepository proposalRepository, StudentRepository studentRepository,
                           CommitteeMemberRepository committeeMemberRepository,
                           ProposalFormRepository proposalFormRepository) {
        this.proposalRepository = proposalRepository;
        this.studentRepository = studentRepository;
        this.committeeMemberRepository = committeeMemberRepository;
        this.proposalFormRepository = proposalFormRepository;
    }
    //submitting a proposal
    public ProposalResponse submitProposal(ProposalRequest proposalRequest) {
        Student student = studentRepository.findById(proposalRequest.studentId()).orElseThrow(()
                -> new EntityNotFoundException("Student not found"));
        Proposal proposal = new Proposal(proposalRequest.title(), proposalRequest.description(), student);
        Proposal savedProposal = proposalRepository.save(proposal);
        return mapToProposalResponse(savedProposal);
    }
    // approving a proposal, done with the committee-member
    //todo adding a logger for who approved the proposal
    public ProposalResponse approveProposal(Long proposalId, ApprovalRequest approvalRequest) {
        Proposal proposal = proposalRepository.findById(proposalId)
                .orElseThrow(() -> new EntityNotFoundException("Proposal not found"));

        CommiteeMember commiteeMember = committeeMemberRepository.findById(approvalRequest.committeeMemberId())
                .orElseThrow(() -> new EntityNotFoundException("CommiteeMember not found"));
        proposal.approve(commiteeMember);
        proposalRepository.save(proposal);
        return mapToProposalResponse(proposal);
    }
    private ProposalResponse mapToProposalResponse(Proposal proposal) {
        return new ProposalResponse(
                proposal.getId(),
                proposal.getTitle(),
                proposal.getDescription(),
                proposal.getStatus().name(),
                proposal.getStudent().getName(),
                proposal.getCommiteeMember() != null ? proposal.getCommiteeMember().getName() : null,
                proposal.getClient() != null ? proposal.getClient().getName() :null
        );
    }

}
