package nl.hu.inno.hulp.monoliet.internship_approvement_process;

import nl.hu.inno.hulp.monoliet.Vacancies.domain.Vacancy;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.Client;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.CommitteeMember;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.Proposal;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.proposal_enumeration.ProposalStatus;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;
import static org.junit.jupiter.api.Assertions.*;

public class ProposalSignedAndApprovedTest {
    private Proposal proposal;
    private Student intern;
    private CommitteeMember committeeMember;
    private Client client;
    private Vacancy vacancy;

    //https://www.digitalocean.com/community/tutorials/mockito-tutorial tutorial for using mockito as mockups
    @BeforeEach //setup to create new variables for each test
    void setUp() {
        intern = mock(Student.class); // Mocking Intern object
        committeeMember = mock(CommitteeMember.class); // Mocking CommitteeMember object
        client = mock(Client.class); // Mocking Client object
        vacancy = mock(Vacancy.class);
        proposal = new Proposal("Test Proposal", "Test Description", intern, vacancy); // Initializing proposal
    }

    @Test
    public void testProposalInitialization() {
        assertEquals(ProposalStatus.SUBMITTED, proposal.getStatus());
        assertEquals("Test Proposal", proposal.getTitle());
        assertEquals("Test Description", proposal.getDescription());
        assertEquals(intern, proposal.getIntern());
    }

    @Test
    public void testApproveProposal() {
        proposal.approve(committeeMember);
        assertEquals(ProposalStatus.APPROVED, proposal.getStatus());
        assertEquals(committeeMember, proposal.getCommitteeMember());
    }

    @Test
    public void testApproveProposalWhenNotSubmitted() {
        proposal.approve(committeeMember);
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            proposal.approve(committeeMember);
        });
        assertEquals("Proposal must be SUBMITTED to be approved", exception.getMessage());
    }

    @Test
    public void testRejectProposal() {
        proposal.reject(committeeMember);
        assertEquals(ProposalStatus.REJECTED, proposal.getStatus());
        assertEquals(committeeMember, proposal.getCommitteeMember());
    }

    @Test
    public void testRejectProposalWhenNotSubmitted() {
        proposal.reject(committeeMember);
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            proposal.reject(committeeMember);
        });
        assertEquals("Proposal must be SUBMITTED to be rejected", exception.getMessage());
    }

    @Test
    public void testSignedByInternWhenApproved() {
        proposal.approve(committeeMember); // Set status to APPROVED
        proposal.signedByIntern();
        assertEquals(ProposalStatus.SIGNED_BY_INTERN, proposal.getStatus());
        assertNotNull(proposal.getStudentSignedDate());
    }
    @Test
    public void testSignedByInternWhenNotApproved() {
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            proposal.signedByIntern();
        });
        assertEquals("Proposal must be APPROVED to be signed", exception.getMessage());
    }
    @Test
    public void testSignedByClient() {
        proposal.approve(committeeMember); // Set status to APPROVED
        proposal.signedByIntern(); // Set status to SIGNED_BY_STUDENT
        proposal.signedByClient(client); // Pass the client object here
        assertEquals(ProposalStatus.SIGNED_BY_CLIENT, proposal.getStatus());
        assertNotNull(proposal.getClientSignedDate());
        assertEquals(client, proposal.getClient());
    }

    @Test
    public void testSignedByClientBeforeStudent() {
        proposal.approve(committeeMember); // Set status to APPROVED
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            proposal.signedByClient(client); // Attempt to sign by client before student
        });
        assertEquals("Proposal must be signed by intern first!", exception.getMessage());
    }

    @Test
    public void testSignedByCommittee() {
        proposal.approve(committeeMember); // Set status to APPROVED
        proposal.signedByIntern(); // Set status to SIGNED_BY_STUDENT
        proposal.signedByClient(client); // Set status to SIGNED_BY_CLIENT
        proposal.signedByCommittee();
        assertEquals(ProposalStatus.SIGNED_BY_COMMITTEE_MEMBER, proposal.getStatus());
        assertNotNull(proposal.getCommitteeSignedDate());
    }

    @Test
    public void testSignedByCommitteeBeforeClient() {
        proposal.approve(committeeMember); // Set status to APPROVED
        proposal.signedByIntern(); // Set status to SIGNED_BY_STUDENT
        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            proposal.signedByCommittee(); // Attempt to sign by committee before client
        });
        assertEquals("Proposal must be signed by client first!", exception.getMessage());
    }


}
