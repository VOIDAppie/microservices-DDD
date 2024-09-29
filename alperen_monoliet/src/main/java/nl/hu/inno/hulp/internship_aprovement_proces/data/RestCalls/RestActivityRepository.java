package nl.hu.inno.hulp.internship_aprovement_proces.data.RestCalls;

import nl.hu.inno.hulp.internship_aprovement_proces.data.fake_repositories.ReadOnlyActivityServiceRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities.FakeActivityResponse;
import org.springframework.context.annotation.Primary;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@Primary
@Component
public class RestActivityRepository implements ReadOnlyActivityServiceRepository {
    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public Optional<FakeActivityResponse> createActivity(Long studentId, String action) {
        ResponseEntity<FakeActivityResponse> response = this.restTemplate.getForEntity("http://localhost:8081/activity", FakeActivityResponse.class);
        if (response.getStatusCode().is2xxSuccessful()) {
            return Optional.of(response.getBody());
        } else {
            return Optional.empty();
        }
    }
}
