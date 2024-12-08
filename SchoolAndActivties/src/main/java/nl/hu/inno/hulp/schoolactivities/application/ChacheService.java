package nl.hu.inno.hulp.schoolactivities.application;

import nl.hu.inno.hulp.schoolactivities.data.interfaces.InternshipCompanyRepository;
import nl.hu.inno.hulp.schoolactivities.data.interfaces.InternshipRepository;
import nl.hu.inno.hulp.schoolactivities.data.interfaces.VacancyRepository;
import nl.hu.inno.hulp.schoolactivities.domain.Internship;
import nl.hu.inno.hulp.schoolactivities.domain.InternshipCompany;
import nl.hu.inno.hulp.schoolactivities.domain.Vacancy;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ChacheService {

    private final InternshipRepository restInternshipRepository;
    private final InternshipCompanyRepository restInternshipCompanyRepository;
    private final VacancyRepository restVacancyRepository;

    private List<Internship> cachedInternships = new ArrayList<>();
    private List<InternshipCompany> cachedInternshipCompanies = new ArrayList<>();
    private List<Vacancy> cachedVacancies = new ArrayList<>();

    private LocalDateTime lastUpdateInternships = LocalDateTime.MIN;
    private LocalDateTime lastUpdateInternshipCompanies = LocalDateTime.MIN;
    private LocalDateTime lastUpdateVacancies = LocalDateTime.MIN;

    public ChacheService(InternshipRepository restInternshipRepository, InternshipCompanyRepository restInternshipCompanyRepository, VacancyRepository restVacancyRepository) {
        this.restInternshipRepository = restInternshipRepository;
        this.restInternshipCompanyRepository = restInternshipCompanyRepository;
        this.restVacancyRepository = restVacancyRepository;
    }

    public List<Internship> getAllInternships() {
        refreshInternships();
        return cachedInternships;
    }

    public List<InternshipCompany> getAllInternshipCompanies() {
        refreshInternshipCompanies();
        return cachedInternshipCompanies;
    }

    public List<Vacancy> getAllVacancies() {
        refreshVacancies();
        return cachedVacancies;
    }

    public List<Internship> getAllInternshipsForSchool(String schoolId) {
        return this.getAllInternships().stream()
                .filter(i -> i.getSchoolId().equals(schoolId))
                .map(i -> new Internship(
                        i.getId(),
                        i.getName(),
                        i.getDescription(),
                        i.getSchoolId(),
                        i.getStudentId()
                ))
                .collect(Collectors.toList());
    }

    public List<InternshipCompany> getCompaniesForVacancies(List<String> vacancyIds) {
        return this.getAllInternshipCompanies().stream()
                .filter(company -> company.getVacancieIds().stream().anyMatch(vacancyIds::contains))
                .map(i -> new InternshipCompany(i.getId(), i.getName(), i.getVacancieIds()))
                .collect(Collectors.toList());
    }

    public List<Vacancy> getVananciesForInternships(List<String> internshipIds)
    {
        return this.getAllVacancies().stream()
                .filter(v -> internshipIds.contains(v.getInternshipId()))
                .map(v -> new Vacancy(v.getId(), v.getName(), v.getVacancyType(), v.getStartInternship(),
                        v.getFinishInternship(), v.getTrainingStructure(), v.getCourse(),
                        v.getHU_semester(), v.getICT_major(), v.getAcademic_year(), v.getInternshipId()))
                .collect(Collectors.toList());
    }

    private void refreshInternships() {
        if (LocalDateTime.now().isAfter(lastUpdateInternships.plusMinutes(10))) {
            List<Internship> internships = restInternshipRepository.getAllInternships();
            if (!internships.isEmpty()) {
                this.cachedInternships = internships;
                this.lastUpdateInternships = LocalDateTime.now();
            }
        }
    }

    private void refreshInternshipCompanies() {
        if (LocalDateTime.now().isAfter(lastUpdateInternshipCompanies.plusMinutes(10))) {
            List<InternshipCompany> companies = restInternshipCompanyRepository.getAllInternshipCompanies();
            if (!companies.isEmpty()) {
                this.cachedInternshipCompanies = companies;
                this.lastUpdateInternshipCompanies = LocalDateTime.now();
            }
        }
    }

    private void refreshVacancies() {
        if (LocalDateTime.now().isAfter(lastUpdateVacancies.plusMinutes(10))) {
            List<Vacancy> vacancies = restVacancyRepository.getAllVacancies();
            if (!vacancies.isEmpty()) {
                this.cachedVacancies = vacancies;
                this.lastUpdateVacancies = LocalDateTime.now();
            }
        }
    }
}
