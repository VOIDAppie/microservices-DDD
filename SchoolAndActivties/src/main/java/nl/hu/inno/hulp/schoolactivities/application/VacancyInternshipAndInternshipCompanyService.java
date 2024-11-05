package nl.hu.inno.hulp.schoolactivities.application;

import nl.hu.inno.hulp.schoolactivities.application.listeners.events.InternshipCompanyEvent;
import nl.hu.inno.hulp.schoolactivities.application.listeners.events.VacancyEvent;
import nl.hu.inno.hulp.schoolactivities.data.DTO.InternshipCompanyResponse;
import nl.hu.inno.hulp.schoolactivities.data.DTO.InternshipResponse;
import nl.hu.inno.hulp.schoolactivities.application.listeners.events.InternshipEvent;
import nl.hu.inno.hulp.schoolactivities.data.DTO.VacancyResponse;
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

@Component
public class VacancyInternshipAndInternshipCompanyService {

    private final InternshipRepository restInternshipRepository;
    private final InternshipCompanyRepository restInternshipCompanyRepository;
    private final VacancyRepository restVacancyRepository;

    private List<Internship> cachedInternships = new ArrayList<>();
    private List<InternshipCompany> cachedInternshipCompanies = new ArrayList<>();
    private List<Vacancy> cachedVacancies = new ArrayList<>();

    private LocalDateTime lastUpdateInternships = LocalDateTime.MIN;
    private LocalDateTime lastUpdateInternshipCompanies = LocalDateTime.MIN;
    private LocalDateTime lastUpdateVacancies = LocalDateTime.MIN;

    public VacancyInternshipAndInternshipCompanyService(InternshipRepository restInternshipRepository, InternshipCompanyRepository restInternshipCompanyRepository, VacancyRepository restVacancyRepository) {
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

    public List<Vacancy> getAllVacanies() {
        refreshVacancies();
        return cachedVacancies;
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
            List<InternshipCompany> internshipCompanies = restInternshipCompanyRepository.getAllCompanies();
            if (!internshipCompanies.isEmpty()) {
                this.cachedInternshipCompanies = internshipCompanies;
                this.lastUpdateInternshipCompanies = LocalDateTime.now();
            }
        }
    }

    private void refreshVacancies() {
        if (LocalDateTime.now().isAfter(lastUpdateVacancies.plusMinutes(10))) {
            List<Vacancy> vacancies = restVacancyRepository.getFilteredVacancies();
            if (!vacancies.isEmpty()) {
                this.cachedVacancies = vacancies;
                this.lastUpdateVacancies = LocalDateTime.now();
            }
        }
    }

    public void processInternshipEvent(InternshipEvent internshipEvent) {
        Internship internship = mapToInternship(internshipEvent.internshipResponse());
        switch (internshipEvent.e()) {
            case ADDED -> cachedInternships.add(internship);
            case UPDATED -> {
                cachedInternships.removeIf(i -> i.getId() == internship.getId());
                cachedInternships.add(internship);
            }
            case DELETED -> cachedInternships.removeIf(i -> i.getId() == internship.getId());
        }
    }

    public void processInternshipCompanyEvent(InternshipCompanyEvent internshipCompanyEvent) {
        InternshipCompany internshipCompany = mapToInternshipCompany(internshipCompanyEvent.internshipCompanyResponse());
        switch (internshipCompanyEvent.e()) {
            case ADDED -> cachedInternshipCompanies.add(internshipCompany);
            case UPDATED ->  {
                cachedInternshipCompanies.removeIf(i -> i.getId() == internshipCompany.getId());
                cachedInternshipCompanies.add(internshipCompany);
            }
            case DELETED -> cachedInternships.removeIf(i -> i.getId() == internshipCompany.getId());
        }
    }

    public void processVacancyEvent(VacancyEvent vacancyEvent) {
        Vacancy vacancy = mapToVacancy(vacancyEvent.vacancyResponse());
        switch (vacancyEvent.e()) {
            case ADDED -> cachedVacancies.add(vacancy);
            case UPDATED ->  {
                cachedVacancies.removeIf(i -> i.getId() == vacancy.getId());
                cachedVacancies.add(vacancy);
            }
            case DELETED -> cachedInternships.removeIf(i -> i.getId() == vacancy.getId());
        }
    }


    private void updateInternship(Internship internship) {
        cachedInternships.removeIf(i -> i.getId() == internship.getId());
        cachedInternships.add(internship);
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
