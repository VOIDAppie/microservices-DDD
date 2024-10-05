package nl.hu.inno.hulp.schoolactivities.data;

import nl.hu.inno.hulp.schoolactivities.data.ReadOnlyInternShipRepository;
import nl.hu.inno.hulp.schoolactivities.domain.fakeEntities.FakeInternship;
import org.springframework.context.annotation.Primary;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Primary
@Component
public class RestFakeInternshipRepository implements ReadOnlyInternShipRepository {

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public List<FakeInternship> getAllInternships() {
        ResponseEntity<FakeInternship[]> response = restTemplate.getForEntity("http://localhost:8080/vacancy/internship", FakeInternship[].class);
        return List.of(response.getBody());
    }
}
