//package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren;
//
//import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.application.VacancyService;
//import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.data.StageRepository;
//import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.*;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//import java.util.*;
//
//@Component
//public class DummyDataRunner implements CommandLineRunner {
//
//    private StageRepository repository;
//
//    public DummyDataRunner(StageRepository repository) {
//        this.repository = repository;
//    }
//
//    @Override
//    public void run(String... args) throws Exception {
//
//        //Contact Personen
//        ContactPersoon contactPersoon1 = new ContactPersoon();
//        contactPersoon1.setData("Thessa van de Loo", "tvandeloo@gmail.com");
//
//        ContactPersoon contactPersoon2 = new ContactPersoon();
//        contactPersoon2.setData("Selinde Leferink", "slinde@gmail.com");
//
//        ContactPersoon contactPersoon3 = new ContactPersoon();
//        contactPersoon3.setData("Faik Danen", "fdanen@gmail.com");
//
//        ContactPersoon contactPersoon4 = new ContactPersoon();
//        contactPersoon4.setData("Winnie Merkx", "wmerkx@gmail.com");
//
//        ContactPersoon contactPersoon5 = new ContactPersoon();
//        contactPersoon5.setData("Helene Horsting", "hhorsting@gmail.com");
//
//
//        //Addressen
//        Adress adress1 = new Adress();
//        adress1.setData(
//                "Eerste van Swindenstraat",
//                505,
//                "Amsterdam",
//                "Nederland",
//                "1093 GB"
//        );
//
//        Adress adress2 = new Adress();
//        adress2.setData(
//                "Emmastraat",
//                1,
//                "Groningen",
//                "Nederland",
//                "9722 EW"
//        );
//
//        Adress adress3 = new Adress();
//        adress3.setData(
//                "IJmeerdijk",
//                4,
//                "Almere",
//                "Nederland",
//                "1361 AA"
//        );
//
//        Adress adress4 = new Adress();
//        adress4.setData(
//                "Eerste van Swindenstraat",
//                505,
//                "Amsterdam",
//                "Nederland",
//                "1093 GB"
//        );
//
//        Adress adress5 = new Adress();
//        adress5.setData(
//                "Eerste van Swindenstraat",
//                505,
//                "Amsterdam",
//                "Nederland",
//                "1093 GB"
//        );
//
//        StageOpdracht stageOpdracht1 = new StageOpdracht("opdracht1", "beschrijving");
//        StageOpdracht stageOpdracht2 = new StageOpdracht("opdracht2", "beschrijving");
//        StageOpdracht stageOpdracht3 = new StageOpdracht("opdracht3", "beschrijving");
//
//        Calendar calendar = Calendar.getInstance();
//        calendar.set(2023, Calendar.SEPTEMBER, 14);
//        Date startDate = calendar.getTime();
//
//        calendar.set(2023, Calendar.DECEMBER, 15);
//        Date endDate = calendar.getTime();
//
//        Stage stage1 = new Stage();
//        stage1.setData(
//                "stage1",
//                stageOpdracht1,
//                "vacancyType1",
//                startDate,
//                endDate,
//                "trainingStructure1",
//                "course1",
//                "HU_semester1",
//                "ICT_major1",
//                "academic_year1",
//                Arrays.asList("monday", "tuesday")
//        );
//
//        Stage stage2 = new Stage();
//        stage2.setData(
//                "stage2",
//                stageOpdracht2,
//                "vacancyType2",
//                startDate,
//                endDate,
//                "trainingStructure2",
//                "course2",
//                "HU_semester2",
//                "ICT_major2",
//                "academic_year2",
//                Arrays.asList("monday", "tuesday", "wednesday")
//        );
//
//        Stage stage3 = new Stage();
//        stage3.setData(
//                "stage3",
//                stageOpdracht3,
//                "vacancyType3",
//                startDate,
//                endDate,
//                "trainingStructure3",
//                "course3",
//                "HU_semester3",
//                "ICT_major3",
//                "academic_year3",
//                Arrays.asList("friday", "saturday", "sunday")
//        );
//
//        StageBedrijf stageBedrijf1 = new StageBedrijf();
//        stageBedrijf1.setAdress(adress1);
//        stageBedrijf1.setContactPersoon(contactPersoon1);
//        stageBedrijf1.setStage(List.of(stage1));
//
//        StageBedrijf stageBedrijf2 = new StageBedrijf();
//        stageBedrijf2.setAdress(adress2);
//        stageBedrijf2.setContactPersoon(contactPersoon2);
//        stageBedrijf2.setStage(List.of(stage2));
//
//        StageBedrijf stageBedrijf3 = new StageBedrijf();
//        stageBedrijf3.setAdress(adress3);
//        stageBedrijf3.setContactPersoon(contactPersoon3);
//        stageBedrijf3.setStage(List.of(stage3));
//
//        StageBedrijf stageBedrijf4 = new StageBedrijf();
//        stageBedrijf4.setAdress(adress4);
//        stageBedrijf4.setContactPersoon(contactPersoon4);
//        stageBedrijf4.setStage(new ArrayList<>());
//
//        StageBedrijf stageBedrijf5 = new StageBedrijf();
//        stageBedrijf5.setAdress(adress5);
//        stageBedrijf5.setContactPersoon(contactPersoon5);
//        stageBedrijf5.setStage(new ArrayList<>());
//
//        this.repository.save(stageBedrijf1);
//        this.repository.save(stageBedrijf2);
//        this.repository.save(stageBedrijf3);
//        this.repository.save(stageBedrijf4);
//        this.repository.save(stageBedrijf5);
//        System.out.println("Hai");
//    }
//}
