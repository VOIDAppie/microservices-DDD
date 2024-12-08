//package nl.hu.inno.hulp;
//
//
//import nl.hu.inno.hulp.data.CompanyRepository;
//import nl.hu.inno.hulp.domain.*;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//import java.util.*;
//
//@Component
//public class DummyDataRunner implements CommandLineRunner {
//
//    private final CompanyRepository companyRepository;
//
//
//    @Autowired
//    public DummyDataRunner(CompanyRepository companyRepository) {
//        this.companyRepository = companyRepository;
//    }
//    @Override
//    public void run(String... args) throws Exception {
//
//        //Contact Personen
//        ContactPersoon contactPersoon1 = new ContactPersoon();
//        contactPersoon1.setData("1", "Thessa van de Loo", "tvandeloo@gmail.com");
//
//        ContactPersoon contactPersoon2 = new ContactPersoon();
//        contactPersoon2.setData("2", "Selinde Leferink", "slinde@gmail.com");
//
//        ContactPersoon contactPersoon3 = new ContactPersoon();
//        contactPersoon3.setData("3", "Faik Danen", "fdanen@gmail.com");
//
//        ContactPersoon contactPersoon4 = new ContactPersoon();
//        contactPersoon4.setData("4", "Winnie Merkx", "wmerkx@gmail.com");
//
//        ContactPersoon contactPersoon5 = new ContactPersoon();
//        contactPersoon5.setData("5", "Helene Horsting", "hhorsting@gmail.com");
//
//
//        //Addressen
//        Adress adress1 = new Adress(
//                "Eerste van Swindenstraat",
//                505,
//                "Amsterdam",
//                "Nederland",
//                "1093 GB"
//        );
//
//        Adress adress2 = new Adress(
//                "Emmastraat",
//                1,
//                "Groningen",
//                "Nederland",
//                "9722 EW"
//        );
//
//        Adress adress3 = new Adress(
//                "IJmeerdijk",
//                4,
//                "Almere",
//                "Nederland",
//                "1361 AA"
//        );
//
//        Adress adress4 = new Adress(
//                "Eerste van Swindenstraat",
//                505,
//                "Amsterdam",
//                "Nederland",
//                "1093 GB"
//        );
//
//        Adress adress5 = new Adress(
//                "Eerste van Swindenstraat",
//                505,
//                "Amsterdam",
//                "Nederland",
//                "1093 GB"
//        );
//
//        InternshipCompany internshipCompany1 = new InternshipCompany("1", "bedrijf1", adress1);
//        internshipCompany1.setContactPersoon(contactPersoon1);
//        internshipCompany1.setVacancy(new ArrayList<>());
//
//        InternshipCompany internshipCompany2 = new InternshipCompany("2", "bedrijf2", adress2);
//        internshipCompany2.setContactPersoon(contactPersoon2);
//        internshipCompany1.setVacancy(new ArrayList<>());
//
//        InternshipCompany internshipCompany3 = new InternshipCompany("3", "bedrijf3", adress3);
//        internshipCompany3.setContactPersoon(contactPersoon3);
//        internshipCompany1.setVacancy(new ArrayList<>());
//
//        InternshipCompany internshipCompany4 = new InternshipCompany("4", "bedrijf4", adress4);
//        internshipCompany4.setContactPersoon(contactPersoon4);
//        internshipCompany1.setVacancy(new ArrayList<>());
//
//        InternshipCompany internshipCompany5 = new InternshipCompany("5", "bedrijf5", adress5);
//        internshipCompany5.setContactPersoon(contactPersoon5);
//        internshipCompany1.setVacancy(new ArrayList<>());
//
//        Internship internship1 = new Internship("1", "opdracht1", "1L", "1L", "beschrijving");
//        Internship internship2 = new Internship("2", "opdracht2", "2L", "1L", "beschrijving");
//        Internship internship3 = new Internship("3", "opdracht3", "3L", "1L","beschrijving");
//        Internship internship4 = new Internship("4", "opdracht4", "4L", "1L","beschrijving");
//        Internship internship5 = new Internship("5", "opdracht5", "5L", "1L","beschrijving");
//        Internship internship6 = new Internship("6", "opdracht6", "6L", "1L","beschrijving");
//
//
//        internship1.setSchoolId("1");
//        internship2.setSchoolId("1");
//        internship3.setSchoolId("1");
//
//        internship4.setSchoolId("2");
//        internship5.setSchoolId("2");
//        internship6.setSchoolId("2");
//
//        internship1.setStudentId("1");
//        internship2.setStudentId("2");
//        internship3.setStudentId("3");
//
//        internship4.setStudentId("4");
//        internship5.setStudentId("5");
//        internship6.setStudentId("6");
//
//        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("Europe/Amsterdam"));
//        calendar.set(2024, Calendar.SEPTEMBER, 1);
//        Date startDate = calendar.getTime();
//
//        calendar.set(2025, Calendar.FEBRUARY, 2);
//        Date endDate = calendar.getTime();
//
//        Vacancy vacancy1 = new Vacancy(
//                "1",
//                "vacancy1",
//                "vacancyType1",
//                startDate,
//                endDate,
//                "trainingStructure3",
//                "course1",
//                "HU_semester1",
//                "ICT_major1",
//                "academic_year1",
//                Arrays.asList("monday", "tuesday")
//        );
//
//
//        Vacancy vacancy2 = new Vacancy(
//                "2",
//                "vacancy2",
//                "vacancyType1",
//                startDate,
//                endDate,
//                "trainingStructure2",
//                "course2",
//                "HU_semester2",
//                "ICT_major1",
//                "academic_year1",
//                Arrays.asList("monday", "tuesday", "wednesday"));
//
//
//
//        Vacancy vacancy3 = new Vacancy(
//                "3",
//                "vacancy3",
//                "vacancyType3",
//                startDate,
//                endDate,
//                "trainingStructure3",
//                "course1",
//                "HU_semester2",
//                "ICT_major1",
//                "academic_year1",
//                Arrays.asList("friday", "saturday", "sunday")
//        );
//        vacancy3.setInternship(internship3);
//
//
//        Vacancy vacancy4 = new Vacancy(
//                "4",
//                "vacancy4",
//                "vacancyType1",
//                startDate,
//                endDate,
//                "trainingStructure3",
//                "course1",
//                "HU_semester1",
//                "ICT_major1",
//                "academic_year2",
//                Arrays.asList("monday", "tuesday"));
//        vacancy4.setInternship(internship4);
//
//
//        Vacancy vacancy5 = new Vacancy(
//                "5",
//                "vacancy5",
//                "vacancyType1",
//                startDate,
//                endDate,
//                "trainingStructure2",
//                "course2",
//                "HU_semester2",
//                "ICT_major1",
//                "academic_year2",
//                Arrays.asList("monday", "tuesday", "wednesday"));
//        vacancy5.setInternship(internship5);
//
//
//        Vacancy vacancy6 = new Vacancy(
//                "6",
//                "vacancy6",
//                "vacancyType3",
//                startDate,
//                endDate,
//                "trainingStructure3",
//                "course1",
//                "HU_semester2",
//                "ICT_major1",
//                "academic_year1",
//                Arrays.asList("friday", "saturday", "sunday")
//        );
//        vacancy6.setInternship(internship6);
//
//
//        internshipCompany1.setVacancy(List.of(vacancy1, vacancy4));
//        internshipCompany2.setVacancy(List.of(vacancy2, vacancy5));
//        internshipCompany3.setVacancy(List.of(vacancy3, vacancy6));
//
//        vacancy1.setInternship(internship1);
//        vacancy2.setInternship(internship2);
//        vacancy3.setInternship(internship3);
//        vacancy4.setInternship(internship4);
//        vacancy5.setInternship(internship5);
//        vacancy6.setInternship(internship6);
//
//
//        this.companyRepository.save(internshipCompany1);
//        this.companyRepository.save(internshipCompany2);
//        this.companyRepository.save(internshipCompany3);
//        this.companyRepository.save(internshipCompany4);
//        this.companyRepository.save(internshipCompany5);
//    }
//}