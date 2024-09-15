package nl.hu.inno.hulp.monoliet;

import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.data.ClientRepository;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.data.CommitteeMemberRepository;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.data.InternRepository;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.data.ProposalRepository;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.Client;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.CommitteeMember;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.Intern;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.Proposal;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.proposal_enumeration.ProposalStatus;
import nl.hu.inno.hulp.monoliet.progressOverview.data.ProgressLogRepository;
import nl.hu.inno.hulp.monoliet.progressOverview.domain.ProgressLog;
import nl.hu.inno.hulp.monoliet.schoolactivities.data.SchoolRepository;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Adress;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Internship;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.School;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class DummyDataRunner implements CommandLineRunner {

    private final SchoolRepository schoolRepository;

    private final InternRepository internRepository;

    private final CommitteeMemberRepository committeeMemberRepository;

    private final ProgressLogRepository progressLogRepository;

    private final ClientRepository clientRepository;
    private final ProposalRepository proposalRepository;

    @Autowired
    public DummyDataRunner(SchoolRepository schoolRepository, InternRepository internRepository,
                           CommitteeMemberRepository committeeMemberRepository, ProgressLogRepository progressLogRepository,
                           ClientRepository clientRepository, ProposalRepository proposalRepository) {
        this.schoolRepository = schoolRepository;
        this.internRepository = internRepository;
        this.committeeMemberRepository = committeeMemberRepository;
        this.progressLogRepository = progressLogRepository;
        this.clientRepository = clientRepository;
        this.proposalRepository = proposalRepository;
    }
    @Override
    public void run(String... args) throws Exception {

        List<Internship> internshipsForSchool1 = new ArrayList<>(Arrays.asList(new Internship(), new Internship()));
        List<Internship> internshipsForSchool2 = new ArrayList<>(Arrays.asList(new Internship(), new Internship()));

        Student student1 = new Student();
        Student student2 = new Student();
        Student student3 = new Student();
        Student student4 = new Student();

        Intern inter1 = new Intern("1", "@");
        Intern inter2 = new Intern("2", "@");
        Intern inter3 = new Intern("3", "@");
        Intern inter4 = new Intern("4", "@");

        CommitteeMember commiteeMember1 = new CommitteeMember("1", "@");

        Client client1 = new Client("MFF", "@");
        Client client2 = new Client("BAS", "@");

        Proposal proposal1 = new Proposal("Proposal for MFFBAS", "Description for MFFBAS", inter1);
        Proposal proposal2 = new Proposal("Proposal for Gemeente Utrecht", "Description for Gemeente Utrecht", inter2);

        List<Student> studentsForSchool1 = new ArrayList<>(Arrays.asList(student1, student2));
        List<Student> studentsForSchool2 = new ArrayList<>(Arrays.asList(student3, student4));

        Adress commonAdress = new Adress("Main Street", 123, "Springfield", "USA", "12345");

        School school1 = new School("School-1", commonAdress, internshipsForSchool1, studentsForSchool1);
        School school2 = new School("School-2", commonAdress, internshipsForSchool2, studentsForSchool2);

        for (Student s : studentsForSchool1) {
            s.setSchool(school1);
        }

        for (Student s : studentsForSchool2) {
            s.setSchool(school2);
        }

        ProgressLog progressLog1 = new ProgressLog(inter1.getId(), 1L, LocalDate.now(), "InternLog", 3);

        this.committeeMemberRepository.save(commiteeMember1);

        this.internRepository.save(inter1);
        this.internRepository.save(inter2);
        this.internRepository.save(inter3);
        this.internRepository.save(inter4);

        this.clientRepository.save(client1);
        this.clientRepository.save(client2);

        this.schoolRepository.save(school1);
        this.schoolRepository.save(school2);

        this.progressLogRepository.save(progressLog1);

        this.proposalRepository.save(proposal1);
        this.proposalRepository.save(proposal2);


    }
}
