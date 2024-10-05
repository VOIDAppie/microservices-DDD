package nl.hu.inno.hulp.monoliet.Vacancies.application;

import jakarta.transaction.Transactional;
import nl.hu.inno.hulp.monoliet.Vacancies.application.DTO.VacancyFilterRequest;
import nl.hu.inno.hulp.monoliet.Vacancies.data.InternshipRepository;
import nl.hu.inno.hulp.monoliet.Vacancies.domain.*;
import nl.hu.inno.hulp.monoliet.Vacancies.domain.exceptions.InternshipCreationException;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.data.ProposalRepository;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.Proposal;
import nl.hu.inno.hulp.monoliet.schoolactivities.application.SchoolService;
import nl.hu.inno.hulp.monoliet.schoolactivities.data.StudentRepository;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Student;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class InternshipService {
    private static InternshipRepository internshipRepository;
    private final StudentRepository studentRepository;
    private final ProposalRepository proposalRepository;

    public InternshipService(InternshipRepository internshipRepository,
                             StudentRepository studentRepository,
                             ProposalRepository proposalRepository) {
        this.internshipRepository = internshipRepository;
        this.studentRepository = studentRepository;
        this.proposalRepository = proposalRepository;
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
    public Optional<Vacancy> getInternshipById(Long vacancyId) {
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

        Optional<Student> optionalStudent = studentRepository.findById(studentId);
        Student student = optionalStudent.orElseThrow(() -> new RuntimeException("Student not found"));

        List<Proposal> allProposals = proposalRepository.findAll();

        Internship internship = vacancy.createInternship(student, allProposals);

        studentRepository.save(student);
        internshipRepository.save(internshipCompany);

        return internship;
    }

    public ThreadLocal<Vacancy> getVacancyById(Long vacancyId) {
        return null;
    }
}
