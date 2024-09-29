package nl.hu.inno.hulp.application;

import jakarta.transaction.Transactional;
import nl.hu.inno.hulp.application.DTO.Proposal;
import nl.hu.inno.hulp.application.DTO.Student;
import nl.hu.inno.hulp.application.DTO.VacancyFilterRequest;
import nl.hu.inno.hulp.data.InternshipRepository;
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

    public InternshipService(InternshipRepository internshipRepository) {
        this.internshipRepository = internshipRepository;
    }

    public InternshipCompany createCompany(String name, String streetName, int streetNumber,
                                           String country, String city, String postcode) {
        Adress adress = new Adress(streetName, streetNumber, country, city  , postcode);
        InternshipCompany internshipCompany = new InternshipCompany(name, adress);
        return internshipRepository.save(internshipCompany);
    }

    public List<Vacancy> getFilteredVacancies(VacancyFilterRequest vacancyFilterRequest) {
        List<InternshipCompany> allCompanies = getAllCompanies();
        List<Vacancy> allInternships = new ArrayList<>();

        for (InternshipCompany internshipCompany : allCompanies) {
            allInternships.addAll(internshipCompany.getVacancies());
        }

        return allInternships.stream()
                .filter(stage ->
                                (vacancyFilterRequest.getName() == null || stage.getName().contains(vacancyFilterRequest.getName())) &&
                                (vacancyFilterRequest.getInternshipTaskName() == null || stage.getInternshipTask().getNaam().contains(vacancyFilterRequest.getInternshipTaskName())) &&
                                (vacancyFilterRequest.getVacancyType() == null || stage.getVacancyType().equals(vacancyFilterRequest.getVacancyType())) &&
                                (vacancyFilterRequest.getStartInternship() == null || !stage.getStartInternship().before(vacancyFilterRequest.getStartInternship())) &&
                                (vacancyFilterRequest.getFinishInternship() == null || !stage.getFinishInternship().after(vacancyFilterRequest.getFinishInternship())) &&
                                (vacancyFilterRequest.getTrainingStructure() == null || stage.getTrainingStructure().equals(vacancyFilterRequest.getTrainingStructure())) &&
                                (vacancyFilterRequest.getCourse() == null || stage.getCourse().equals(vacancyFilterRequest.getCourse())) &&
                                (vacancyFilterRequest.getHU_semester() == null || stage.getHU_semester().equals(vacancyFilterRequest.getHU_semester())) &&
                                (vacancyFilterRequest.getICT_major() == null || stage.getICT_major().equals(vacancyFilterRequest.getICT_major())) &&
                                (vacancyFilterRequest.getAcademic_year() == null || stage.getAcademic_year().equals(vacancyFilterRequest.getAcademic_year()))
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

        System.out.println("this is the student id in service: " + studentId);

        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<Student> response = restTemplate.getForEntity("http://localhost:8081/student/" + studentId, Student.class);
        Student student = Objects.requireNonNull(response.getBody());


        ResponseEntity<Proposal[]> proposalResponse = restTemplate.getForEntity("http://localhost:8083/proposals", Proposal[].class);
        List<Proposal> allProposals = List.of(Objects.requireNonNull(proposalResponse.getBody()));

        Internship internship = vacancy.createInternship(student, allProposals);

        internshipRepository.save(internshipCompany);

        return internship;
    }
}
