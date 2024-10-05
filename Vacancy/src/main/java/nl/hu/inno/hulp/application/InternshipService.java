package nl.hu.inno.hulp.application;

import jakarta.transaction.Transactional;
import nl.hu.inno.hulp.application.DTO.Proposal;
import nl.hu.inno.hulp.application.DTO.Student;
import nl.hu.inno.hulp.data.InternshipRepository;
import nl.hu.inno.hulp.data.readOnly.DTO.ProposalDTO;
import nl.hu.inno.hulp.data.readOnly.DTO.StudentDTO;
import nl.hu.inno.hulp.data.readOnly.ReadOnlyProposalRepository;
import nl.hu.inno.hulp.data.readOnly.ReadOnlyStudentRepository;
import nl.hu.inno.hulp.domain.Adress;
import nl.hu.inno.hulp.domain.Internship;
import nl.hu.inno.hulp.domain.InternshipCompany;
import nl.hu.inno.hulp.domain.Vacancy;
import nl.hu.inno.hulp.domain.exceptions.InternshipCreationException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class InternshipService {
    private static InternshipRepository internshipRepository;
    private static ReadOnlyStudentRepository readOnlyStudentRepository;
    private static ReadOnlyProposalRepository readOnlyProposalRepository;

    public InternshipService(InternshipRepository internshipRepository,
                             ReadOnlyStudentRepository readOnlyStudentRepository,
                             ReadOnlyProposalRepository readOnlyProposalRepository) {
        this.internshipRepository = internshipRepository;
        this.readOnlyStudentRepository = readOnlyStudentRepository;
        this.readOnlyProposalRepository = readOnlyProposalRepository;
    }

    public InternshipCompany createCompany(String name, String streetName, int streetNumber,
                                           String country, String city, String postcode) {
        Adress adress = new Adress(streetName, streetNumber, country, city  , postcode);
        InternshipCompany internshipCompany = new InternshipCompany(name, adress);
        return internshipRepository.save(internshipCompany);
    }

    public List<Vacancy> getFilteredVacancies(
            String name, String vacancyType, Date startInternship, Date finishInternship, String trainingStructure,
            String course, String huSemester, String ictMajor, String academicYear
    ) {
        List<InternshipCompany> allCompanies = getAllCompanies();
        List<Vacancy> allInternships = new ArrayList<>();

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

        internshipRepository.save(internshipCompany);
        return vacancy;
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
        return internshipRepository.findById(id);
    }

    public static List<InternshipCompany> getAllCompanies() {
        return internshipRepository.findAll();
    }

    public Internship startNewInternship(Long vacancyId, Long studentId) throws InternshipCreationException {

        //Get all companies, and then check for if a company with said vacancyId exists
        List<InternshipCompany> allCompanies = getAllCompanies();
        InternshipCompany internshipCompany = null;
        Vacancy vacancy = null;

        //Find the company with the specified vacancy based on the vacancyId
        for (InternshipCompany company : allCompanies) {
            Optional<Vacancy> vacancyOptional = company.getVacancies().stream()
                    .filter(vacancyItem -> vacancyItem.getId().equals(vacancyId))
                    .findFirst();
            if (vacancyOptional.isPresent()) {
                //set the vacancy and company objects
                internshipCompany = company;
                vacancy = vacancyOptional.orElseThrow(() -> new RuntimeException("Vacancy not found"));
                break;
            }
        }

        //Ensure that the company exists
        if (internshipCompany == null) {
            throw new RuntimeException("No company with the specified vacancy found");
        }

        StudentDTO studentDTO = readOnlyStudentRepository.findStudentById(studentId);
        Student student = new Student(studentDTO.getId(), studentDTO.getName(), studentDTO.getInternships());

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
        internshipRepository.save(internshipCompany);

        return internship;
    }

}