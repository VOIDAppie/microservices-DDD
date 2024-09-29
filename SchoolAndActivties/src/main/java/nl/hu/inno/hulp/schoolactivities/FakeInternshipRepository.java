package nl.hu.inno.hulp.schoolactivities;

import nl.hu.inno.hulp.schoolactivities.domain.fakeEntities.FakeInternship;
import org.apache.coyote.Response;
import org.springframework.context.annotation.Primary;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Primary
@Component
public class FakeInternshipRepository implements ReadOnlyInternShipRepository{

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public List<FakeInternship> findInternshipsBySchool(Long id) {
        ResponseEntity<FakeInternship[]> response = restTemplate.getForEntity("http://localhost:8080/vacancy/" + id, FakeInternship[].class);
        return List.of(response.getBody());
    }
}
