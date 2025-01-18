package nl.hu.inno.hulp;

import nl.hu.inno.hulp.internship_aprovement_proces.data.ClientRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.data.CommitteeMemberRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.data.ProposalRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.Client;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.CommitteeMember;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.Proposal;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.external_entities.Student;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.external_entities.Vacancy;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.proposal_value_object.ProposalDescription;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.proposal_value_object.ProposalTitle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DummyDataRunner implements CommandLineRunner {
    private final CommitteeMemberRepository committeeMemberRepository;
    private final ClientRepository clientRepository;
    private final ProposalRepository proposalRepository;

    @Autowired
    public DummyDataRunner(CommitteeMemberRepository committeeMemberRepository, ClientRepository clientRepository, ProposalRepository proposalRepository) {
        this.committeeMemberRepository = committeeMemberRepository;
        this.clientRepository = clientRepository;
        this.proposalRepository = proposalRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Student inter1 = new Student("1", "Alperen Elcik", "alperen.elcik@student.hu.nl");
        Student inter2 = new Student("2", "Dirk van Dijk", "dirk.vandijk@student.hu.nl");

        CommitteeMember committeeMember1 = new CommitteeMember("1", "Hans.schaalburg@studentenraad.hu.nl", "Hans Schaalburg");

        Client client1 = new Client("1", "MFF", "MFF@Utrecht.nl");
        Client client2 = new Client("2", "BAS", "BAS@Utrecht.nl");

        Vacancy vacancy1 = new Vacancy("1", "Software Development stage");
        Vacancy vacancy2 = new Vacancy("2", "Business Development stage");

        // Create Title and Description value objects
        ProposalTitle title1 = new ProposalTitle("Proposal for MFFBAS");
        ProposalDescription description1 = new ProposalDescription("Description for MFFBAS");
        Proposal proposal1 = new Proposal(title1, description1, inter1, vacancy1);

        ProposalTitle title2 = new ProposalTitle("Proposal for Gemeente Utrecht");
        ProposalDescription description2 = new ProposalDescription("Description for Gemeente Utrecht");
        Proposal proposal2 = new Proposal(title2, description2, inter2, vacancy2);

        // Save dummy data to repositories
        this.committeeMemberRepository.save(committeeMember1);
        this.proposalRepository.save(proposal1);
        this.proposalRepository.save(proposal2);
        this.clientRepository.save(client1);
        this.clientRepository.save(client2);
    }
}
