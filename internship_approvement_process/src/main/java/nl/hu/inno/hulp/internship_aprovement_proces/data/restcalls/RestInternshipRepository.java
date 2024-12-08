package nl.hu.inno.hulp.internship_aprovement_proces.data.restcalls;

import nl.hu.inno.hulp.internship_aprovement_proces.data.external_repositories.InternshipServiceRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.external_entities.Vacancy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;
@Primary
@Component
public class RestInternshipRepository implements InternshipServiceRepository {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${internship.service.base-url}")
    private String baseUrl;

    @Override
    public Optional<Vacancy> getVacancyById(String vacancyId) {
        String url = baseUrl + "/vacancy/" + vacancyId;
        ResponseEntity<Vacancy> response = this.restTemplate.getForEntity(url, Vacancy.class);
        System.out.println("Fetching vacancy with ID: " + vacancyId + " from URL: " + url);
        if (response.getStatusCode().is2xxSuccessful()) {

            return Optional.of(response.getBody());
        } else {
            return Optional.empty();
        }

    }
}
