package nl.hu.inno.hulp.application;

import jakarta.transaction.Transactional;
import nl.hu.inno.hulp.application.DTO.responses.InternshipCompanyResponse;
import nl.hu.inno.hulp.application.DTO.responses.InternshipResponse;
import nl.hu.inno.hulp.application.DTO.responses.VacancyResponse;
import nl.hu.inno.hulp.data.readOnly.interfaces.ReadOnlyProposalRepository;
import nl.hu.inno.hulp.data.readOnly.interfaces.ReadOnlyStudentRepository;
import nl.hu.inno.hulp.domain.Proposal;
import nl.hu.inno.hulp.domain.Student;
import nl.hu.inno.hulp.data.CompanyRepository;
import nl.hu.inno.hulp.data.readOnly.DTO.ProposalDTO;
import nl.hu.inno.hulp.data.readOnly.DTO.StudentDTO;
import nl.hu.inno.hulp.data.readOnly.RestReadOnlyProposalRepository;
import nl.hu.inno.hulp.data.readOnly.RestReadOnlyStudentRepository;
import nl.hu.inno.hulp.domain.Adress;
import nl.hu.inno.hulp.domain.Internship;
import nl.hu.inno.hulp.domain.InternshipCompany;
import nl.hu.inno.hulp.domain.Vacancy;
import nl.hu.inno.hulp.domain.exceptions.InternshipCreationException;
import nl.hu.inno.hulp.messaging.Event;
import nl.hu.inno.hulp.messaging.EventPublisherService;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class VacancyService {
    private final EventPublisherService eventPublisherService;
    private static CompanyRepository companyRepository;
    private static ReadOnlyStudentRepository readOnlyStudentRepository;
    private static ReadOnlyProposalRepository readOnlyProposalRepository;

    public VacancyService(EventPublisherService eventPublisherService,
            CompanyRepository companyRepository,
                          ReadOnlyStudentRepository readOnlyStudentRepository,
                          ReadOnlyProposalRepository restReadOnlyProposalRepository) {
        this.eventPublisherService = eventPublisherService;
        this.companyRepository = companyRepository;
        this.readOnlyStudentRepository = readOnlyStudentRepository;
        this.readOnlyProposalRepository = restReadOnlyProposalRepository;
    }

    public InternshipCompany createCompany(String name, String streetName, int streetNumber,
                                           String country, String city, String postcode) {
        Adress adress = new Adress(streetName, streetNumber, country, city  , postcode);
        InternshipCompany internshipCompany = new InternshipCompany(name, adress);

        eventPublisherService.sendInternshipCompanyEvent(Event.ADDED,
                new InternshipCompanyResponse(internshipCompany.getId(), internshipCompany.getName(),
                        internshipCompany.getVacancies().stream().map(Vacancy::getId).collect(Collectors.toList())));
        return companyRepository.save(internshipCompany);
    }

    public List<Vacancy> getFilteredVacancies(
            String name, String vacancyType, Date startInternship, Date finishInternship, String trainingStructure,
            String course, String huSemester, String ictMajor, String academicYear
    ) {
        List<InternshipCompany> allCompanies = getAllCompanies();
        List<Vacancy> allInternships = new ArrayList<>();

//      get all vacancies
        for (InternshipCompany internshipCompany : allCompanies) {
            allInternships.addAll(internshipCompany.getVacancies());
        }

        return allInternships.stream()
                .filter(stage ->
                        (name == null || stage.getName().contains(name)) &&
                        (vacancyType == null || stage.getVacancyType().equals(vacancyType)) &&
                        (startInternship == null || !stage.getStartInternship().before(startInternship)) &&
                        (finishInternship == null || !stage.getFinishInternship().after(finishInternship)) &&
                        (trainingStructure == null || stage.getTrainingStructure().equals(trainingStructure)) &&
                        (course == null || stage.getCourse().equals(course)) &&
                        (huSemester == null || stage.getHU_semester().equals(huSemester)) &&
                        (ictMajor == null || stage.getICT_major().equals(ictMajor)) &&
                         (academicYear == null || stage.getAcademic_year().equals(academicYear))
                )
                .collect(Collectors.toList());
    }

    public Vacancy createVacancy(Long companyId, String name, String vacancyType,
                                 Date startInternship, Date finishInternship,
                                 String trainingStructure, String course, String huSemester,
                                 String ictMajor, String academicYear) {

        Optional<InternshipCompany> company = this.getCompanyById(companyId);
        InternshipCompany internshipCompany = company.orElseThrow(() -> new RuntimeException("company not found"));
        List<String> workdays = List.of("Monday", "Tuesday", "Wednesday", "Thursday", "Friday");

        Vacancy vacancy = new Vacancy(name, vacancyType, startInternship,
                finishInternship, trainingStructure, course, huSemester,
                ictMajor, academicYear, workdays);

        internshipCompany.addVacancy(vacancy);

        companyRepository.save(internshipCompany);

        eventPublisherService.sendVacancyEvent(Event.ADDED, new VacancyResponse(vacancy.getId(), vacancy.getName()));
        return vacancy;
    }

    public Internship startNewInternship(Long vacancyId, Long studentId) throws InternshipCreationException {

        InternshipCompany internshipCompany = findCompanyByVacancyId(vacancyId);

        Optional<Vacancy> vacancyOptional = getVacancyById(vacancyId);
        Vacancy vacancy = vacancyOptional.orElseThrow(() ->
                new RuntimeException("No vacancy with id " + vacancyId + " found"));

        StudentDTO studentDTO = readOnlyStudentRepository.findStudentById(studentId);
        Student student = new Student(studentDTO.getId(), studentDTO.getName(), studentDTO.getSchoolId(), null);

        List<ProposalDTO> proposalDTOS = readOnlyProposalRepository.findAll();
        List<Proposal> proposals = proposalDTOS.stream().map(
                proposalDTO -> new Proposal(
                        proposalDTO.getVacancyId(),
                        proposalDTO.getStudentName(),
                        proposalDTO.getDescription(),
                        proposalDTO.getStatus()
                )
        ).collect(Collectors.toList());


        Internship internship = vacancy.createInternship(student, proposals);
        companyRepository.save(internshipCompany);

        eventPublisherService.sendInternshipEvent(Event.ADDED, new InternshipResponse(
                internship.getId(),
                internship.getNaam(),
                internship.getDescription(),
                internship.getSchoolId(),
                internship.getStudentId()));
        return internship;
    }

    //checken of Vacancy bestaat, op internet gezocht hoe streams werken.
    public Optional<Vacancy> getVacancyById(Long vacancyId) {
        List<InternshipCompany> allCompanies = getAllCompanies();
        for (InternshipCompany company : allCompanies) {
            Optional<Vacancy> vacancyOptional = company.getVacancies().stream()
                    .filter(vacancy -> vacancy.getId().equals(vacancyId))
                    .findFirst();
            if (vacancyOptional.isPresent()) {
                return vacancyOptional;
            }
        }
        return Optional.empty();
    }

    public InternshipCompany findCompanyByVacancyId(Long vacancyId) {
        List<InternshipCompany> allCompanies = getAllCompanies();
        for (InternshipCompany company : allCompanies) {
            Optional<Vacancy> vacancyOptional = company.getVacancies().stream()
                    .filter(vacancyItem -> vacancyItem.getId().equals(vacancyId))
                    .findFirst();
            if (vacancyOptional.isPresent()) {
                return company;
            }
        }
        throw new RuntimeException("No company with the specified vacancy found");
    }

    public List<Internship> getAllInternships() {
        List<InternshipCompany> allCompanies = getAllCompanies();
        List<Internship> internships = new ArrayList<>();

        for (InternshipCompany company : allCompanies) {
            List<Vacancy> vacancies = company.getVacancies();

            for (Vacancy vacancy : vacancies) {
                Internship internship = vacancy.getInternship();

                if (internship != null) {
                    internships.add(internship);
                }
            }
        }
        return internships;
    }

    public Optional<InternshipCompany> getCompanyById(Long id) {
        return companyRepository.findById(id);
    }

    public static List<InternshipCompany> getAllCompanies() {
        return companyRepository.findAll();
    }
}