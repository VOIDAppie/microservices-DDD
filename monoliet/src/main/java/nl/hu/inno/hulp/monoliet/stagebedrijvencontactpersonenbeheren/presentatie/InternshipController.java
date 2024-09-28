package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.presentatie;

import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.application.DTO.*;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.application.InternshipService;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.InternshipCompany;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.exceptions.StageBedrijfCouldNotBeCreated;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/internship")
public class InternshipController {

    private final InternshipService internshipService;

    public InternshipController(InternshipService internshipService) {
        this.internshipService = internshipService;
    }

    @PostMapping
    public InternshipCompanyResponse createStageBedrijf(@RequestBody CompanyRequest companyRequest) {
        try {
            InternshipCompany internshipCompany = this.internshipService.createCompany(companyRequest.getName(),
                    companyRequest.getStreetName(), companyRequest.getStreetNumber(), companyRequest.getCountry(),
                    companyRequest.getCity(), companyRequest.getPostcode());
            return new InternshipCompanyResponse(internshipCompany.getId(), internshipCompany.getName());
        } catch (StageBedrijfCouldNotBeCreated exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR, exception.getMessage()
            );
        }
    }

    @GetMapping("/{id}")
    public InternshipCompany findStageBedrijfById(@PathVariable Long id) {
        try {
            Optional<InternshipCompany> stageBedrijfOptional = this.internshipService.getStageBedrijfById(id);
            return stageBedrijfOptional.orElseThrow(() -> new RuntimeException("stage bedrijf not found"));
        } catch (RuntimeException exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR, exception.getMessage()
            );
        }
    }

    @GetMapping("/company")
    public List<InternshipCompanyResponse> getAllInternships() {
        try {
            return this.internshipService.getAllStageBedrijf().stream()
                    .map(internshipCompany -> new InternshipCompanyResponse(internshipCompany.getId(), internshipCompany.getName()))
                    .collect(Collectors.toList());
        } catch (RuntimeException exception) {
            throw new ResponseStatusException(
                    HttpStatus.
                            NOT_FOUND,
                    exception.getMessage()
            );
        }
    }

    @GetMapping
    public List<InternshipResponse> getFilteredInternships(
            @RequestBody InternshipFilterRequest internshipFilterRequest
    ) {
        try {
            return this.internshipService.getFileterdInternships(internshipFilterRequest).stream()
                    .map(internship -> new InternshipResponse(
                            internship.getId(),
                            internship.getName(),
                            internship.getInternshipCompany(),
                            internship.getInternshipTask().getNaam(),
                            internship.getVacancyType(),
                            internship.getStartInternship(),
                            internship.getFinishInternship(),
                            internship.getTrainingStructure(),
                            internship.getCourse(),
                            internship.getHU_semester(),
                            internship.getICT_major(),
                            internship.getAcademic_year()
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
