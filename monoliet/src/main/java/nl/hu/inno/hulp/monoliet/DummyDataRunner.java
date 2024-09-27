package nl.hu.inno.hulp.monoliet;

import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.data.ClientRepository;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.data.CommitteeMemberRepository;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.data.ProposalRepository;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.Client;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.CommitteeMember;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.Proposal;
import nl.hu.inno.hulp.monoliet.progressOverview.data.ProgressLogRepository;
import nl.hu.inno.hulp.monoliet.progressOverview.domain.ProgressLog;
import nl.hu.inno.hulp.monoliet.schoolactivities.data.SchoolRepository;
import nl.hu.inno.hulp.monoliet.schoolactivities.data.StudentRepository;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Adress;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.School;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Student;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.data.InternshipRepository;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.ContactPersoon;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.InternshipCompany;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.InternshipTask;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.*;

@Component
public class DummyDataRunner implements CommandLineRunner {

    private final SchoolRepository schoolRepository;

    private final CommitteeMemberRepository committeeMemberRepository;

    private final ProgressLogRepository progressLogRepository;

    private final ClientRepository clientRepository;
    private final ProposalRepository proposalRepository;

    private InternshipRepository internshipRepository;

    private StudentRepository studentRepository;

    @Autowired
    public DummyDataRunner(SchoolRepository schoolRepository, StudentRepository studentRepository,
                           CommitteeMemberRepository committeeMemberRepository, ProgressLogRepository progressLogRepository,
                           ClientRepository clientRepository, ProposalRepository proposalRepository,
                           InternshipRepository internshipRepository) {
        this.schoolRepository = schoolRepository;
        this.studentRepository = studentRepository;
        this.committeeMemberRepository = committeeMemberRepository;
        this.progressLogRepository = progressLogRepository;
        this.clientRepository = clientRepository;
        this.proposalRepository = proposalRepository;
        this.internshipRepository = internshipRepository;
    }
    @Override
    public void run(String... args) throws Exception {

        List<Stage> internshipsForSchool1 = new ArrayList<>(Arrays.asList(new Stage(), new Stage()));
        List<Stage> internshipsForSchool2 = new ArrayList<>(Arrays.asList(new Stage(), new Stage()));

//        Student student1 = new Student();
//        Student student2 = new Student();
//        Student student3 = new Student();
//        Student student4 = new Student();

        Student inter1 = new Student("1", "@");
        Student inter2 = new Student("2", "@");
        Student inter3 = new Student("3", "@");
        Student inter4 = new Student("4", "@");

        CommitteeMember commiteeMember1 = new CommitteeMember("1", "@");

        Client client1 = new Client("MFF", "@");
        Client client2 = new Client("BAS", "@");

        Proposal proposal1 = new Proposal("Proposal for MFFBAS", "Description for MFFBAS", inter1);
        Proposal proposal2 = new Proposal("Proposal for Gemeente Utrecht", "Description for Gemeente Utrecht", inter2);

        List<Student> studentsForSchool1 = new ArrayList<>(Arrays.asList(inter1, inter2));
        List<Student> studentsForSchool2 = new ArrayList<>(Arrays.asList(inter3, inter4));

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

        this.schoolRepository.save(school1);
        this.schoolRepository.save(school2);

        this.studentRepository.save(inter1);
        this.studentRepository.save(inter2);
        this.studentRepository.save(inter3);
        this.studentRepository.save(inter4);

        this.clientRepository.save(client1);
        this.clientRepository.save(client2);



        this.progressLogRepository.save(progressLog1);

        this.proposalRepository.save(proposal1);
        this.proposalRepository.save(proposal2);



        //Contact Personen
        ContactPersoon contactPersoon1 = new ContactPersoon();
        contactPersoon1.setData("Thessa van de Loo", "tvandeloo@gmail.com");

        ContactPersoon contactPersoon2 = new ContactPersoon();
        contactPersoon2.setData("Selinde Leferink", "slinde@gmail.com");

        ContactPersoon contactPersoon3 = new ContactPersoon();
        contactPersoon3.setData("Faik Danen", "fdanen@gmail.com");

        ContactPersoon contactPersoon4 = new ContactPersoon();
        contactPersoon4.setData("Winnie Merkx", "wmerkx@gmail.com");

        ContactPersoon contactPersoon5 = new ContactPersoon();
        contactPersoon5.setData("Helene Horsting", "hhorsting@gmail.com");


        //Addressen
        nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Adress adress1 = new nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Adress();
        adress1.setData(
                "Eerste van Swindenstraat",
                505,
                "Amsterdam",
                "Nederland",
                "1093 GB"
        );

        nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Adress adress2 = new nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Adress();
        adress2.setData(
                "Emmastraat",
                1,
                "Groningen",
                "Nederland",
                "9722 EW"
        );

        nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Adress adress3 = new nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Adress();
        adress3.setData(
                "IJmeerdijk",
                4,
                "Almere",
                "Nederland",
                "1361 AA"
        );

        nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Adress adress4 = new nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Adress();
        adress4.setData(
                "Eerste van Swindenstraat",
                505,
                "Amsterdam",
                "Nederland",
                "1093 GB"
        );

        nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Adress adress5 = new nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Adress();
        adress5.setData(
                "Eerste van Swindenstraat",
                505,
                "Amsterdam",
                "Nederland",
                "1093 GB"
        );

        InternshipCompany internshipCompany1 = new InternshipCompany("bedrijf1");
        internshipCompany1.setAdress(adress1);
        internshipCompany1.setContactPersoon(contactPersoon1);
        internshipCompany1.setStage(new ArrayList<>());

        InternshipCompany internshipCompany2 = new InternshipCompany("bedrijf2");
        internshipCompany2.setAdress(adress2);
        internshipCompany2.setContactPersoon(contactPersoon2);
        internshipCompany1.setStage(new ArrayList<>());

        InternshipCompany internshipCompany3 = new InternshipCompany("bedrijf3");
        internshipCompany3.setAdress(adress3);
        internshipCompany3.setContactPersoon(contactPersoon3);
        internshipCompany1.setStage(new ArrayList<>());

        InternshipCompany internshipCompany4 = new InternshipCompany("bedrijf4");
        internshipCompany4.setAdress(adress4);
        internshipCompany4.setContactPersoon(contactPersoon4);
        internshipCompany1.setStage(new ArrayList<>());

        InternshipCompany internshipCompany5 = new InternshipCompany("bedrijf5");
        internshipCompany5.setAdress(adress5);
        internshipCompany5.setContactPersoon(contactPersoon5);
        internshipCompany1.setStage(new ArrayList<>());

        InternshipTask internshipTask1 = new InternshipTask("opdracht1", "beschrijving");
        InternshipTask internshipTask2 = new InternshipTask("opdracht2", "beschrijving");
        InternshipTask internshipTask3 = new InternshipTask("opdracht3", "beschrijving");
        InternshipTask internshipTask4 = new InternshipTask("opdracht4", "beschrijving");
        InternshipTask internshipTask5 = new InternshipTask("opdracht5", "beschrijving");
        InternshipTask internshipTask6 = new InternshipTask("opdracht6", "beschrijving");

        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("Europe/Amsterdam"));
        calendar.set(2024, Calendar.SEPTEMBER, 1, 9, 0, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        Date startDate = calendar.getTime();

        calendar.set(2025, Calendar.FEBRUARY, 2, 0, 0, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        Date endDate = calendar.getTime();

        nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Stage stage1 = new nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Stage();
        stage1.setData(
                "stage1",
                internshipTask1,
                "vacancyType1",
                startDate,
                endDate,
                "trainingStructure3",
                "course1",
                "HU_semester1",
                "ICT_major1",
                "academic_year1",
                Arrays.asList("monday", "tuesday")
        );

        nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Stage stage2 = new nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Stage();
        stage2.setData(
                "stage2",
                internshipTask2,
                "vacancyType1",
                startDate,
                endDate,
                "trainingStructure2",
                "course2",
                "HU_semester2",
                "ICT_major1",
                "academic_year1",
                Arrays.asList("monday", "tuesday", "wednesday")
        );

        nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Stage stage3 = new nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Stage();
        stage3.setData(
                "stage3",
                internshipTask3,
                "vacancyType3",
                startDate,
                endDate,
                "trainingStructure3",
                "course1",
                "HU_semester2",
                "ICT_major1",
                "academic_year1",
                Arrays.asList("friday", "saturday", "sunday")
        );

        nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Stage stage4 = new nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Stage();
        stage4.setData(
                "stage4",
                internshipTask4,
                "vacancyType1",
                startDate,
                endDate,
                "trainingStructure3",
                "course1",
                "HU_semester1",
                "ICT_major1",
                "academic_year2",
                Arrays.asList("monday", "tuesday")
        );

        nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Stage stage5 = new nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Stage();
        stage5.setData(
                "stage5",
                internshipTask5,
                "vacancyType1",
                startDate,
                endDate,
                "trainingStructure2",
                "course2",
                "HU_semester2",
                "ICT_major1",
                "academic_year2",
                Arrays.asList("monday", "tuesday", "wednesday")
        );

        nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Stage stage6 = new nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Stage();
        stage6.setData(
                "stage6",
                internshipTask6,
                "vacancyType3",
                startDate,
                endDate,
                "trainingStructure3",
                "course1",
                "HU_semester2",
                "ICT_major1",
                "academic_year1",
                Arrays.asList("friday", "saturday", "sunday")
        );


        internshipCompany1.setStage(List.of(stage1, stage4));
        internshipCompany2.setStage(List.of(stage2, stage5));
        internshipCompany3.setStage(List.of(stage3, stage6));


        this.internshipRepository.save(internshipCompany1);
        this.internshipRepository.save(internshipCompany2);
        this.internshipRepository.save(internshipCompany3);
        this.internshipRepository.save(internshipCompany4);
        this.internshipRepository.save(internshipCompany5);
    }
}
