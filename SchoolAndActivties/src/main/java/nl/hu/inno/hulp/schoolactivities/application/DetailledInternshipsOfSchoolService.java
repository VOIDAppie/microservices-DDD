package nl.hu.inno.hulp.schoolactivities.application;

import nl.hu.inno.hulp.schoolactivities.application.DTO.response.DetailledInternshipsOfSchoolResponse;
import nl.hu.inno.hulp.schoolactivities.application.listeners.events.InternshipCompanyEvent;
import nl.hu.inno.hulp.schoolactivities.application.listeners.events.VacancyEvent;
import nl.hu.inno.hulp.schoolactivities.data.DTO.InternshipCompanyResponse;
import nl.hu.inno.hulp.schoolactivities.data.DTO.InternshipResponse;
import nl.hu.inno.hulp.schoolactivities.application.listeners.events.InternshipEvent;
import nl.hu.inno.hulp.schoolactivities.data.DTO.VacancyResponse;
import nl.hu.inno.hulp.schoolactivities.data.interfaces.StudentRepository;
import nl.hu.inno.hulp.schoolactivities.domain.Internship;
import nl.hu.inno.hulp.schoolactivities.domain.InternshipCompany;
import nl.hu.inno.hulp.schoolactivities.domain.Vacancy;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DetailledInternshipsOfSchoolService {

    private final StudentRepository studentRepository;

    private final ChacheService chacheService;

    public DetailledInternshipsOfSchoolService(StudentRepository studentRepository, ChacheService chacheService) {
        this.studentRepository = studentRepository;
        this.chacheService = chacheService;
    }

    private List<String> internshipsToIds(List<Internship> internships)
    {
        return internships.stream().map(Internship::getId).collect(Collectors.toList());
    }

    private List<String> vacanciesToIds(List<Vacancy> vacancies)
    {
        return vacancies.stream().map(Vacancy::getId).collect(Collectors.toList());
    }


    public List<DetailledInternshipsOfSchoolResponse> getDetailledInternshipsOfSchool(String schoolId) {
        List<Internship> internships = chacheService.getAllInternshipsForSchool(schoolId);
        List<String> internshipIds = internshipsToIds(internships);

        List<Vacancy> vacancies = chacheService.getVananciesForInternships(internshipIds);
        List<String> vacancyIds = vacanciesToIds(vacancies);

        List<InternshipCompany> companies = chacheService.getCompaniesForVacancies(vacancyIds);

        return buildDetailledInternshipsResponse(internships, vacancies, companies);
    }

    private List<DetailledInternshipsOfSchoolResponse> buildDetailledInternshipsResponse(List<Internship> internships, List<Vacancy> vacancies, List<InternshipCompany> companies)
    {
        return internships.stream()
                .flatMap(internship -> vacancies.stream()
                        .filter(vacancy -> vacancy.getInternshipId().equals(internship.getId()))
                        .flatMap(vacancy -> companies.stream()
                                .filter(company -> company.getVacancieIds().contains(vacancy.getId()))
                                .map(company -> {
                                    String studentId = internship.getStudentId();
                                    String studentName = studentRepository.findById(studentId).get().getName();
                                    return new DetailledInternshipsOfSchoolResponse(
                                            internship.getId(),
                                            internship.getName(),
                                            internship.getDescription(),
                                            company.getId(),
                                            company.getName(),
                                            studentId,
                                            studentName,
                                            vacancy.getId(),
                                            vacancy.getName(),
                                            vacancy.getVacancyType()
                                    );
                                })
                        )
                )
                .collect(Collectors.toList());
    }

    public void processInternshipEvent(InternshipEvent internshipEvent) {
        Internship internship = mapToInternship(internshipEvent.internshipResponse());
        switch (internshipEvent.e()) {
            case ADDED -> chacheService.getAllInternships().add(internship);
            case UPDATED -> {
                chacheService.getAllInternships().removeIf(i -> i.getId() == internship.getId());
                chacheService.getAllInternships().add(internship);
            }
            case DELETED -> chacheService.getAllInternships().removeIf(i -> i.getId() == internship.getId());
        }
    }

    public void processInternshipCompanyEvent(InternshipCompanyEvent internshipCompanyEvent) {
        InternshipCompany internshipCompany = mapToInternshipCompany(internshipCompanyEvent.internshipCompanyResponse());
        switch (internshipCompanyEvent.e()) {
            case ADDED -> chacheService.getAllInternshipCompanies().add(internshipCompany);
            case UPDATED ->  {
                chacheService.getAllInternshipCompanies().removeIf(i -> i.getId() == internshipCompany.getId());
                chacheService.getAllInternshipCompanies().add(internshipCompany);
            }
            case DELETED -> chacheService.getAllInternshipCompanies().removeIf(i -> i.getId() == internshipCompany.getId());
        }
    }

    public void processVacancyEvent(VacancyEvent vacancyEvent) {
        Vacancy vacancy = mapToVacancy(vacancyEvent.vacancyResponse());
        switch (vacancyEvent.e()) {
            case ADDED -> chacheService.getAllVacancies().add(vacancy);
            case UPDATED ->  {
                chacheService.getAllVacancies().removeIf(i -> i.getId() == vacancy.getId());
                chacheService.getAllVacancies().add(vacancy);
            }
            case DELETED -> chacheService.getAllVacancies().removeIf(i -> i.getId() == vacancy.getId());
        }
    }

    private Internship mapToInternship(InternshipResponse response) {
        return new Internship(
                response.getId(),
                response.getName(),
                response.getDescription(),
                response.getSchoolId(),
                response.getStudentId()
        );
    }

    private InternshipCompany mapToInternshipCompany(InternshipCompanyResponse response) {
        return new InternshipCompany(
                response.getId(),
                response.getName(),
                response.getVacancieIds()
        );
    }

    private Vacancy mapToVacancy(VacancyResponse response) {
        return new Vacancy(
                response.getId(),
                response.getName(),
                response.getVacancyType(),
                response.getStartInternship(),
                response.getFinishInternship(),
                response.getTrainingStructure(),
                response.getCourse(),
                response.getHU_semester(),
                response.getICT_major(),
                response.getAcademic_year(),
                response.getInternshipId()
        );
    }
}
