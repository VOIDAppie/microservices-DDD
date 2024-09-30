package nl.hu.inno.hulp;

import nl.hu.inno.hulp.application.DTO.Proposal;
import nl.hu.inno.hulp.application.DTO.Student;
import nl.hu.inno.hulp.data.InternshipRepository;
import nl.hu.inno.hulp.domain.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.*;

@Component
public class DummyDataRunner implements CommandLineRunner {

    private InternshipRepository internshipRepository;


    @Autowired
    public DummyDataRunner(InternshipRepository internshipRepository) {
        this.internshipRepository = internshipRepository;
    }
    @Override
    public void run(String... args) throws Exception {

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
        Adress adress1 = new Adress();
        adress1.setData(
                "Eerste van Swindenstraat",
                505,
                "Amsterdam",
                "Nederland",
                "1093 GB"
        );

        Adress adress2 = new Adress();
        adress2.setData(
                "Emmastraat",
                1,
                "Groningen",
                "Nederland",
                "9722 EW"
        );

        Adress adress3 = new Adress();
        adress3.setData(
                "IJmeerdijk",
                4,
                "Almere",
                "Nederland",
                "1361 AA"
        );

        Adress adress4 = new Adress();
        adress4.setData(
                "Eerste van Swindenstraat",
                505,
                "Amsterdam",
                "Nederland",
                "1093 GB"
        );

        Adress adress5 = new Adress();
        adress5.setData(
                "Eerste van Swindenstraat",
                505,
                "Amsterdam",
                "Nederland",
                "1093 GB"
        );

        InternshipCompany internshipCompany1 = new InternshipCompany("bedrijf1", adress1);
        internshipCompany1.setContactPersoon(contactPersoon1);
        internshipCompany1.setStage(new ArrayList<>());

        InternshipCompany internshipCompany2 = new InternshipCompany("bedrijf2", adress2);
        internshipCompany2.setContactPersoon(contactPersoon2);
        internshipCompany1.setStage(new ArrayList<>());

        InternshipCompany internshipCompany3 = new InternshipCompany("bedrijf3", adress3);
        internshipCompany3.setContactPersoon(contactPersoon3);
        internshipCompany1.setStage(new ArrayList<>());

        InternshipCompany internshipCompany4 = new InternshipCompany("bedrijf4", adress4);
        internshipCompany4.setContactPersoon(contactPersoon4);
        internshipCompany1.setStage(new ArrayList<>());

        InternshipCompany internshipCompany5 = new InternshipCompany("bedrijf5", adress5);
        internshipCompany5.setContactPersoon(contactPersoon5);
        internshipCompany1.setStage(new ArrayList<>());

        Internship internship1 = new Internship("opdracht1", "beschrijving");
        Internship internship2 = new Internship("opdracht2", "beschrijving");
        Internship internship3 = new Internship("opdracht3", "beschrijving");
        Internship internship4 = new Internship("opdracht4", "beschrijving");
        Internship internship5 = new Internship("opdracht5", "beschrijving");
        Internship internship6 = new Internship("opdracht6", "beschrijving");

        internship1.setSchoolId(1L);
        internship2.setSchoolId(1L);
        internship3.setSchoolId(1L);

        internship4.setSchoolId(2L);
        internship5.setSchoolId(2L);
        internship6.setSchoolId(2L);

        internship1.setStudentId(1L);
        internship2.setStudentId(2L);
        internship3.setStudentId(5L);

        internship4.setStudentId(3L);
        internship5.setStudentId(4L);
        internship6.setStudentId(6L);

        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("Europe/Amsterdam"));
        calendar.set(2024, Calendar.SEPTEMBER, 1, 9, 0, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        Date startDate = calendar.getTime();

        calendar.set(2025, Calendar.FEBRUARY, 2, 0, 0, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        Date endDate = calendar.getTime();

        Vacancy vacancy1 = new Vacancy();
        vacancy1.setData(
                "stage1",
                internship1,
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

        Vacancy vacancy2 = new Vacancy();
        vacancy2.setData(
                "stage2",
                internship2,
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

        Vacancy vacancy3 = new Vacancy();
        vacancy3.setData(
                "stage3",
                internship3,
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

        Vacancy vacancy4 = new Vacancy();
        vacancy4.setData(
                "stage4",
                internship4,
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

        Vacancy vacancy5 = new Vacancy();
        vacancy5.setData(
                "stage5",
                internship5,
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

        Vacancy vacancy6 = new Vacancy();
        vacancy6.setData(
                "stage6",
                internship6,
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


        internshipCompany1.setStage(List.of(vacancy1, vacancy4));
        internshipCompany2.setStage(List.of(vacancy2, vacancy5));
        internshipCompany3.setStage(List.of(vacancy3, vacancy6));

        vacancy1.setInternship(internship1);
        vacancy2.setInternship(internship2);
        vacancy3.setInternship(internship3);
        vacancy4.setInternship(internship4);
        vacancy5.setInternship(internship5);
        vacancy6.setInternship(internship6);



        this.internshipRepository.save(internshipCompany1);
        this.internshipRepository.save(internshipCompany2);
        this.internshipRepository.save(internshipCompany3);
        this.internshipRepository.save(internshipCompany4);
        this.internshipRepository.save(internshipCompany5);
    }
}