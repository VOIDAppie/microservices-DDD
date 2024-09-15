package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren;

import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.data.InternshipRepository;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class DummyDataRunnerPawel implements CommandLineRunner {

    private InternshipRepository repository;

    public DummyDataRunnerPawel(InternshipRepository repository) {
        this.repository = repository;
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

        Stage stage1 = new Stage();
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

        Stage stage2 = new Stage();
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

        Stage stage3 = new Stage();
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

        Stage stage4 = new Stage();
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

        Stage stage5 = new Stage();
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

        Stage stage6 = new Stage();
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


        this.repository.save(internshipCompany1);
        this.repository.save(internshipCompany2);
        this.repository.save(internshipCompany3);
        this.repository.save(internshipCompany4);
        this.repository.save(internshipCompany5);
        System.out.println("Hai");
    }
}
