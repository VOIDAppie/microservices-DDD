package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.presentatie;

import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.application.DTO.AdressRequest;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.application.DTO.CompanyRequest;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.application.DTO.ContactPersonRequest;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.application.DTO.StageBedrijfResponse;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.application.VacancyService;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.StageBedrijf;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.exceptions.StageBedrijfCouldNotBeCreated;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/company")
public class VacancyController {

    private final VacancyService vacancyService;

    public VacancyController(VacancyService vacancyService) {
        this.vacancyService = vacancyService;
    }

    @PostMapping
    public StageBedrijfResponse createStageBedrijf(@RequestBody CompanyRequest companyRequest) {
        try {
            StageBedrijf stageBedrijf = this.vacancyService.createStageBedrijf(companyRequest.getName());
            return new StageBedrijfResponse(stageBedrijf.getId(), stageBedrijf.getName());
        } catch (StageBedrijfCouldNotBeCreated exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR, exception.getMessage()
            );
        }
    }

    @PostMapping("{id}/adress")
    public StageBedrijf createAdress(@PathVariable Long id, @RequestBody AdressRequest adressRequest) {
        try {
            return this.vacancyService.createAdress(adressRequest.getStreetName(), adressRequest.getStreetNumber(),
                    adressRequest.getCity(), adressRequest.getCountry(), adressRequest.getPostcode(),
                    id);
        } catch (StageBedrijfCouldNotBeCreated exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR, exception.getMessage()
            );
        }
    }

    @PostMapping("{id}/contactperson")
    public StageBedrijf createContactPerson(@PathVariable Long id, @RequestBody ContactPersonRequest contactPersonRequest) {
        try {
            return this.vacancyService.createContactPersoon(contactPersonRequest.getName(),
                    contactPersonRequest.getEmail(), id);
        } catch (StageBedrijfCouldNotBeCreated exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR, exception.getMessage()
            );
        }
    }

    @GetMapping("/{id}")
    public StageBedrijf findStageBedrijfById(@PathVariable Long id) {
        try {
            Optional<StageBedrijf> stageBedrijfOptional = this.vacancyService.getStageBedrijfById(id);
            return stageBedrijfOptional.orElseThrow(() -> new RuntimeException("stage bedrijf not found"));
        } catch (RuntimeException exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR, exception.getMessage()
            );
        }
    }

    @GetMapping
    public List<StageBedrijfResponse> getAllGames() {
        try {
            return this.vacancyService.getAllStageBedrijf().stream()
                    .map(stageBedrijf -> new StageBedrijfResponse(stageBedrijf.getId(), stageBedrijf.getName()))
                    .collect(Collectors.toList());
        } catch (RuntimeException exception) {
            throw new ResponseStatusException(
                    HttpStatus.
                            NOT_FOUND,
                    exception.getMessage()
            );
        }
    }
}
