//package nl.hu.inno.hulp.application;
//
//import nl.hu.inno.hulp.data.CompanyRepository;
//import nl.hu.inno.hulp.data.readOnly.DTO.ProposalDTO;
//import nl.hu.inno.hulp.data.readOnly.DTO.StudentDTO;
//import nl.hu.inno.hulp.data.readOnly.RestReadOnlyProposalRepository;
//import nl.hu.inno.hulp.data.readOnly.RestReadOnlyStudentRepository;
//import nl.hu.inno.hulp.domain.dateNormalizer.DateUtils;
//import nl.hu.inno.hulp.domain.*;
//import nl.hu.inno.hulp.messaging.EventPublisherService;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.params.ParameterizedTest;
//import org.junit.jupiter.params.provider.Arguments;
//import org.junit.jupiter.params.provider.MethodSource;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//
//import java.util.*;
//import java.util.stream.Collectors;
//import java.util.stream.Stream;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.mock;
//import static org.mockito.Mockito.when;
//
//
//class VacancyServiceTest {
//
//    @Mock
//    private EventPublisherService eventPublisherService;
//
//    @Mock
//    private CompanyRepository companyRepository;
//
//    @InjectMocks
//    private VacancyService vacancyService;
//
//    @Mock
//    private RestReadOnlyStudentRepository restReadOnlyStudentRepository;
//
//    @Mock
//    private RestReadOnlyProposalRepository restReadOnlyProposalRepository;
//
//
//    @BeforeEach
//    void init() {
//        MockitoAnnotations.openMocks(this);
//
//        companyRepository = mock(CompanyRepository.class);
//        vacancyService = new VacancyService(
//                eventPublisherService,
//                companyRepository,
//                restReadOnlyStudentRepository,
//                restReadOnlyProposalRepository
//        );
//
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
//        InternshipCompany internshipCompany1 = new InternshipCompany("bedrijf1", adress1);
//        internshipCompany1.setContactPersoon(contactPersoon1);
//        internshipCompany1.setVacancy(new ArrayList<>());
//
//        InternshipCompany internshipCompany2 = new InternshipCompany("bedrijf2", adress2);
//        internshipCompany2.setContactPersoon(contactPersoon2);
//        internshipCompany1.setVacancy(new ArrayList<>());
//
//        InternshipCompany internshipCompany3 = new InternshipCompany("bedrijf3", adress3);
//        internshipCompany3.setContactPersoon(contactPersoon3);
//        internshipCompany1.setVacancy(new ArrayList<>());
//
//        InternshipCompany internshipCompany4 = new InternshipCompany("bedrijf4", adress4);
//        internshipCompany4.setContactPersoon(contactPersoon4);
//        internshipCompany1.setVacancy(new ArrayList<>());
//
//        InternshipCompany internshipCompany5 = new InternshipCompany("bedrijf5", adress5);
//        internshipCompany5.setContactPersoon(contactPersoon5);
//        internshipCompany1.setVacancy(new ArrayList<>());
//
//
//        Internship internship3 = new Internship("opdracht3", 3L, 1L, "beschrijving");
//        Internship internship4 = new Internship("opdracht4", 4L, 1L, "beschrijving");
//        Internship internship5 = new Internship("opdracht5", 5L, 1L, "beschrijving");
//        Internship internship6 = new Internship("opdracht6", 6L, 1L, "beschrijving");
//
//
//        internship3.setSchoolId(1L);
//        internship4.setSchoolId(2L);
//        internship5.setSchoolId(2L);
//        internship6.setSchoolId(2L);
//
//
//        internship3.setStudentId(5L);
//        internship4.setStudentId(3L);
//        internship5.setStudentId(4L);
//        internship6.setStudentId(6L);
//
//        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("Europe/Amsterdam"));
//        calendar.set(2024, Calendar.SEPTEMBER, 1);
//
//        calendar.set(2025, Calendar.FEBRUARY, 2);
//
//        Date startDate = DateUtils.normalizeDate(calendar.getTime());
//        Date endDate = DateUtils.normalizeDate(calendar.getTime());
//
//        Vacancy vacancy1 = new Vacancy(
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
//        Vacancy vacancy2 = new Vacancy(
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
//        Vacancy vacancy3 = new Vacancy(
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
//        ProposalDTO readyToGoProposal = new ProposalDTO(
//                1L,
//                "proposalTitle",
//                "description from prop",
//                ProposalStatus.SIGNED_BY_COMMITTEE_MEMBER,
//                "1",
//                "1",
//                "1",
//                1L);
//
//        ProposalDTO submittedProposal = new ProposalDTO(
//                2L,
//                "proposalTitle",
//                "description from prop",
//                ProposalStatus.SUBMITTED,
//                "1",
//                "1",
//                "2",
//                2L);
//
//        ProposalDTO incorrectProposal = new ProposalDTO(
//                3L,
//                "proposalTitle",
//                "description from prop",
//                ProposalStatus.SUBMITTED,
//                "1",
//                "1",
//                "2",
//                2L);
//
//        StudentDTO student1 = new StudentDTO(
//                1L,
//                "1",
//                "@",
//                1L
//        );
//
//        StudentDTO student2 = new StudentDTO(
//                2L,
//                "2",
//                "@",
//                1L
//        );
//
//
//        internshipCompany1.setVacancy(List.of(vacancy1, vacancy4));
//        internshipCompany2.setVacancy(List.of(vacancy2, vacancy5));
//        internshipCompany3.setVacancy(List.of(vacancy3, vacancy6));
//
//
//        this.companyRepository.save(internshipCompany1);
//        this.companyRepository.save(internshipCompany2);
//        this.companyRepository.save(internshipCompany3);
//        this.companyRepository.save(internshipCompany4);
//        this.companyRepository.save(internshipCompany5);
//
//
//        List<InternshipCompany> allCompanies = List.of(internshipCompany1, internshipCompany2, internshipCompany3);
//
//        when(companyRepository.findAll()).thenReturn(allCompanies);
//        when(restReadOnlyProposalRepository.findAll()).thenReturn(List.of(readyToGoProposal, submittedProposal, incorrectProposal));
//        when(restReadOnlyStudentRepository.findStudentById(1L)).thenReturn(student1);
//        when(restReadOnlyStudentRepository.findStudentById(2L)).thenReturn(student2);
//    }
//
//    static Stream<Arguments> filterExamples() {
//        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("Europe/Amsterdam"));
//        calendar.set(2024, Calendar.SEPTEMBER, 1);
//
//        calendar.set(2025, Calendar.FEBRUARY, 2);
//
//        Date startDate = DateUtils.normalizeDate(calendar.getTime());
//        Date endDate = DateUtils.normalizeDate(calendar.getTime());
//
//        return Stream.of(
//                Arguments.of("vacancy3", null, null, null, null, null, null, null, null, List.of("vacancy3")),
//                Arguments.of(null, "vacancyType1", null, null, null, null, null, null, null, List.of("vacancy1", "vacancy2", "vacancy4", "vacancy5")),
//                Arguments.of(null, null, startDate, null, null, null, null, null, null, List.of("vacancy1", "vacancy2", "vacancy3", "vacancy4", "vacancy5", "vacancy6")),
//                Arguments.of(null, null, null, endDate, null, null, null, null, null, List.of("vacancy1", "vacancy2", "vacancy3", "vacancy4", "vacancy5", "vacancy6")),
//                Arguments.of(null, null, null, null, "trainingStructure3", null, null, null, null, List.of("vacancy1", "vacancy3", "vacancy4", "vacancy6")),
//                Arguments.of(null, null, null, null, null, "course1", null, null, null, List.of("vacancy1", "vacancy3", "vacancy4", "vacancy6")),
//                Arguments.of(null, null, null, null, null, null, "HU_semester2", null, null, List.of("vacancy2", "vacancy3", "vacancy5", "vacancy6")),
//                Arguments.of(null, null, null, null, null, null, null, "ICT_major1", null, List.of("vacancy1", "vacancy2", "vacancy3", "vacancy4", "vacancy5", "vacancy6")),
//                Arguments.of(null, null, null, null, null, null, null, null, "academic_year1", List.of("vacancy1", "vacancy2", "vacancy3", "vacancy6")),
//                Arguments.of("bla", null, null, null, null, null, null, null, null, new ArrayList<String>())
//                );
//    }
//
//
//    @ParameterizedTest
//    @DisplayName("All filters work accordingly")
//    @MethodSource("filterExamples")
//    void testGetFilteredVacancies(String name, String vacancyType, Date startInternship, Date finishInternship,
//                                  String trainingStructure, String course, String huSemester, String ictMajor,
//                                  String academicYear, List<String> expectedVacancies) {
//
//        List<Vacancy> roughResult = vacancyService.getFilteredVacancies(
//                name, vacancyType, startInternship, finishInternship, trainingStructure,
//                course, huSemester, ictMajor, academicYear
//        );
//        List<String> resultVacancies = roughResult.stream()
//                .map(Vacancy::getName)
//                .sorted()
//                .collect(Collectors.toList());
//
//        assertEquals(expectedVacancies, resultVacancies);
//    }
//
//
////    @Test
////    void internshipSuccesfullyMade() throws InternshipCreationException {
////
////        Internship internship = internshipService.startNewInternship(
////                1L,
////                1L
////        );
////
////        assertNotNull(internship);
////    }
//
//
////https://stackoverflow.com/questions/2469911/how-do-i-assert-my-exception-message-with-junit-test-annotation
////    @Test
////    void internshipCannotBeMadeBecauseProposalNotSignedByCommitee() throws InternshipCreationException {
////
////        try {
////            internshipService.startNewInternship(
////                    2L,
////                    2L
////            );
////        } catch (InternshipCreationException e) {
////            String message = "Current vacancy has an already active internship";
////            assertEquals(message, e.getMessage());
////            throw e;
////        }
////        fail("Current vacancy has an already active internship exception did not throw");
////    }
//}