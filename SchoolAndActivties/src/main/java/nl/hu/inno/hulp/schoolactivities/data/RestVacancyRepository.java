package nl.hu.inno.hulp.schoolactivities.data;

import nl.hu.inno.hulp.schoolactivities.data.DTO.VacancyResponse;
import nl.hu.inno.hulp.schoolactivities.data.interfaces.VacancyRepository;
import nl.hu.inno.hulp.schoolactivities.domain.Vacancy;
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

    @Override
    public List<Vacancy> getFilteredVacancies()
    {
        try {
            ResponseEntity<VacancyResponse[]> response = restTemplate.getForEntity("http://localhost:8080/vacancy/filtered", VacancyResponse[].class);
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
        }  catch (RestClientException e) {
            System.out.println("Fout bij het ophalen van de stages: " + e.getMessage());
        }
        return new ArrayList<>();
    }
}
