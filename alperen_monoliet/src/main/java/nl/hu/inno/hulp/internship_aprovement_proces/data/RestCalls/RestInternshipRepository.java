package nl.hu.inno.hulp.internship_aprovement_proces.data.RestCalls;

import nl.hu.inno.hulp.internship_aprovement_proces.data.fake_repositories.ReadOnlyInternshipServiceRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities.FakeVacancy;
import org.springframework.context.annotation.Primary;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;
@Primary
@Component
public class RestInternshipRepository implements ReadOnlyInternshipServiceRepository {

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public Optional<FakeVacancy> getVacancyById(Long vacancyId) {
        ResponseEntity<FakeVacancy> response = this.restTemplate.getForEntity("http://localhost:8080/vacancy/" + vacancyId, FakeVacancy.class);
        System.out.println(vacancyId);
        if (response.getStatusCode().is2xxSuccessful()) {

            return Optional.of(response.getBody());
        } else {
            return Optional.empty();
        }

    }
}
