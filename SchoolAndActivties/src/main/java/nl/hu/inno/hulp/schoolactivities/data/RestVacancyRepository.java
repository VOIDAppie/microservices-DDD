package nl.hu.inno.hulp.schoolactivities.data;

import nl.hu.inno.hulp.schoolactivities.data.DTO.VacancyResponse;
import nl.hu.inno.hulp.schoolactivities.data.interfaces.VacancyRepository;
import nl.hu.inno.hulp.schoolactivities.domain.Vacancy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.*;
import java.util.stream.Collectors;

//@Primary
@Component
public class RestVacancyRepository implements VacancyRepository {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${vacancy.service.base-url}")
    public String vacancySubnet;

    @Override
    public List<Vacancy> getAllVacancies()
    {
        try {
            ResponseEntity<VacancyResponse[]> response = restTemplate.getForEntity(vacancySubnet+"vacancy/filtered", VacancyResponse[].class);
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                return Arrays.stream(response.getBody())
                        .map(r -> new Vacancy(
                                r.getId(),
                                r.getName(),
                                r.getVacancyType(),
                                r.getStartInternship(),
                                r.getFinishInternship(),
                                r.getTrainingStructure(),
                                r.getCourse(),
                                r.getHU_semester(),
                                r.getICT_major(),
                                r.getAcademic_year(),
                                r.getInternshipId()
                        )).collect(Collectors.toList());
            }
        }   catch (RestClientException e) {
            System.out.println("Fout bij het ophalen van de stages: " + e.getMessage());
        }
        return new ArrayList<>();
    }

    @Override
    public List<Vacancy> getVanciesForInternships(List<String> internshipIds)
    {
        return this.getAllVacancies().stream()
                .filter(v -> internshipIds.contains(v.getInternshipId()))
                .map(v -> new Vacancy(v.getId(), v.getName(), v.getVacancyType(), v.getStartInternship(),
                        v.getFinishInternship(), v.getTrainingStructure(), v.getCourse(),
                        v.getHU_semester(), v.getICT_major(), v.getAcademic_year(), v.getInternshipId()))
                .collect(Collectors.toList());
    }
}

