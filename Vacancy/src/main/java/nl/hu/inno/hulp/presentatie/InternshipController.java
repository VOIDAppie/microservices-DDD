package nl.hu.inno.hulp.presentatie;


import nl.hu.inno.hulp.application.DTO.requests.CompanyRequest;
import nl.hu.inno.hulp.application.DTO.requests.StudentIdRequest;
import nl.hu.inno.hulp.application.DTO.requests.VacancyRequest;
import nl.hu.inno.hulp.application.DTO.responses.InternshipCompanyResponse;
import nl.hu.inno.hulp.application.DTO.responses.InternshipResponse;
import nl.hu.inno.hulp.application.DTO.responses.VacancyResponse;
import nl.hu.inno.hulp.application.InternshipService;
import nl.hu.inno.hulp.domain.Internship;
import nl.hu.inno.hulp.domain.InternshipCompany;
import nl.hu.inno.hulp.domain.Vacancy;
import nl.hu.inno.hulp.domain.exceptions.InternshipCreationException;
import nl.hu.inno.hulp.domain.exceptions.StageBedrijfCouldNotBeCreated;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/vacancy")
public class InternshipController {

    private final InternshipService internshipService;

    public InternshipController(InternshipService internshipService) {
        this.internshipService = internshipService;
    }

    @PostMapping
    public InternshipCompanyResponse createCompany(@RequestBody CompanyRequest companyRequest) {
        try {
            InternshipCompany internshipCompany = this.internshipService.createCompany(companyRequest.getName(),
                    companyRequest.getStreetName(), companyRequest.getStreetNumber(), companyRequest.getCountry(),
                    companyRequest.getCity(), companyRequest.getPostcode());
            return new InternshipCompanyResponse(internshipCompany.getId(), internshipCompany.getName(), internshipCompany.getVacancies()
                    .stream().map(Vacancy::getId).collect(Collectors.toList()));
        } catch (StageBedrijfCouldNotBeCreated exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR, exception.getMessage()
            );
        }
    }

    @GetMapping("/{vacancyId}")
    public VacancyResponse getVacancy(@PathVariable Long vacancyId) {
        try {
            Optional<Vacancy> vacancy = Optional.of(internshipService.getVacancyById(vacancyId).get());
            return new VacancyResponse(vacancy.get().getId(), vacancy.get().getName());
        } catch (RuntimeException exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR, exception.getMessage()
            );
        }
    }

    @PostMapping("/{companyId}")
    public VacancyResponse createVacancy(@PathVariable Long companyId, @RequestBody VacancyRequest vacancyRequest) {
        try {
            Vacancy vacancy = this.internshipService.createVacancy(
                    companyId,
                    vacancyRequest.getName(),
                    vacancyRequest.getVacancyType(),
                    vacancyRequest.getStartInternship(),
                    vacancyRequest.getFinishInternship(),
                    vacancyRequest.getTrainingStructure(),
                    vacancyRequest.getCourse(),
                    vacancyRequest.getHU_semester(),
                    vacancyRequest.getICT_major(),
                    vacancyRequest.getAcademic_year()
            );

            return new VacancyResponse(vacancy.getId(), vacancy.getName());

        } catch (StageBedrijfCouldNotBeCreated exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR, exception.getMessage()
            );
        }
    }

    @PostMapping("/{vacancyId}/internship")
    InternshipResponse startNewInternship(
            @PathVariable Long vacancyId,
            @RequestBody StudentIdRequest studentIdRequest
    ) {
        try {
            Internship internship = this.internshipService.startNewInternship(
                    vacancyId, studentIdRequest.getStudentId()
            );
            return new InternshipResponse(internship.getId(), internship.getNaam(), internship.getDescription(), internship.getSchoolId(), internship.getStudentId());
        } catch (StageBedrijfCouldNotBeCreated exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR, exception.getMessage()
            );
        } catch (InternshipCreationException e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/company/{id}")
    public InternshipCompany findCompanyById(@PathVariable Long id) {
        try {
            Optional<InternshipCompany> companyOptional = this.internshipService.getCompanyById(id);
            return companyOptional.orElseThrow(() -> new RuntimeException("company not found"));
        } catch (RuntimeException exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR, exception.getMessage()
            );
        }
    }

    @GetMapping("/company")
    public List<InternshipCompanyResponse> getAllCompanies() {
        try {
            return this.internshipService.getAllCompanies().stream()
                    .map(internshipCompany -> new InternshipCompanyResponse(internshipCompany.getId(), internshipCompany.getName(), internshipCompany.getVacancies()
                            .stream().map(Vacancy::getId).collect(Collectors.toList())))
                    .collect(Collectors.toList());
        } catch (RuntimeException exception) {
            throw new ResponseStatusException(
                    HttpStatus.
                            NOT_FOUND,
                    exception.getMessage()
            );
        }
    }

    @GetMapping("/internship")
    public List<InternshipResponse> getAllInternships() {
        try {
            return this.internshipService.getAllInternships().stream()
                    .map(internship -> new InternshipResponse(
                            internship.getId(),
                            internship.getNaam(),
                            internship.getDescription(),
                            internship.getSchoolId(),
                            internship.getStudentId()
                    )).collect(Collectors.toList());
        } catch (RuntimeException exception) {
            throw new ResponseStatusException(
                    HttpStatus.
                            NOT_FOUND,
                    exception.getMessage()
            );
        }
    }

    @GetMapping("/filtered")
    public List<VacancyRequest> getFilteredInternships(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String vacancyType,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date startInternship,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date finishInternship,
            @RequestParam(required = false) String trainingStructure,
            @RequestParam(required = false) String course,
            @RequestParam(required = false) String huSemester,
            @RequestParam(required = false) String ictMajor,
            @RequestParam(required = false) String academicYear
    ) {
        try {
            return this.internshipService.getFilteredVacancies(name,
                            vacancyType, startInternship, finishInternship,
                            trainingStructure, course, huSemester, ictMajor, academicYear).stream()
                    .map(internship -> new VacancyRequest(
                            internship.getId(),
                            internship.getName(),
                            internship.getVacancyType(),
                            internship.getStartInternship(),
                            internship.getFinishInternship(),
                            internship.getTrainingStructure(),
                            internship.getCourse(),
                            internship.getHU_semester(),
                            internship.getICT_major(),
                            internship.getAcademic_year(),
                            internship.getInternship() != null ? internship.getInternship().getId() : null
                    )).collect(Collectors.toList());
        } catch (RuntimeException exception) {
            throw new ResponseStatusException(
                    HttpStatus.
                            NOT_FOUND,
                    exception.getMessage()
            );
        }
    }
}
