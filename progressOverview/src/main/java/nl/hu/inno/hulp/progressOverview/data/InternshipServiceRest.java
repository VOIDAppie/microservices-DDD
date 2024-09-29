package nl.hu.inno.hulp.progressOverview.data;

import nl.hu.inno.hulp.progressOverview.data.dto.Internship;
import org.springframework.context.annotation.Primary;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Primary
@Component
public class InternshipServiceRest implements InternshipService{
    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public List<Internship> getAllInternships() {
        ResponseEntity<Internship[]> response = this.restTemplate.getForEntity("http://localhost:8082/vacancy/internship", Internship[].class);
        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
            return List.of(response.getBody());
        } else {
            return List.of();
        }
    }
}
