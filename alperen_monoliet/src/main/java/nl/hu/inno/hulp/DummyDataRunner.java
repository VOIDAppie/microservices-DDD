package nl.hu.inno.hulp;

import nl.hu.inno.hulp.internship_aprovement_proces.data.ClientRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.data.CommitteeMemberRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.data.ProposalRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.Client;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.CommitteeMember;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.Proposal;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities.FakeStudent;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities.FakeVacancy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DummyDataRunner implements CommandLineRunner {
    private final CommitteeMemberRepository committeeMemberRepository;


    private final ClientRepository clientRepository;
    private final ProposalRepository proposalRepository;
    @Autowired
    public DummyDataRunner(CommitteeMemberRepository committeeMemberRepository,ClientRepository clientRepository, ProposalRepository proposalRepository) {
        this.committeeMemberRepository = committeeMemberRepository;
        this.clientRepository = clientRepository;
        this.proposalRepository = proposalRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        FakeStudent inter1 = new FakeStudent(1L,"1", "@");
        FakeStudent inter2 = new FakeStudent(2L, "2", "@");
        FakeStudent inter3 = new FakeStudent(3L,"3", "@");
        FakeStudent inter4 = new FakeStudent(4L,"4", "@");

        CommitteeMember commiteeMember1 = new CommitteeMember("1", "@");

        Client client1 = new Client("MFF", "@");
        Client client2 = new Client("BAS", "@");

        FakeVacancy vacancy1 = new FakeVacancy(1L, "titel");
        FakeVacancy vacancy2 = new FakeVacancy(2L, "titel");

        Proposal proposal1 = new Proposal("Proposal for MFFBAS", "Description for MFFBAS", inter1, vacancy1);
        Proposal proposal2 = new Proposal("Proposal for Gemeente Utrecht", "Description for Gemeente Utrecht", inter2, vacancy2);

        this.committeeMemberRepository.save(commiteeMember1);
        this.proposalRepository.save(proposal1);
        this.proposalRepository.save(proposal2);
        this.clientRepository.save(client1);
        this.clientRepository.save(client2);

    }
}
