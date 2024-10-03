package nl.hu.inno.hulp.progressOverview.data;

import nl.hu.inno.hulp.progressOverview.data.dto.InternshipResponse;
import org.springframework.context.annotation.Primary;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Primary
@Component
public class InternshipServiceRest implements InternshipService{
    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public List<InternshipResponse> getAllInternships() {
        ResponseEntity<InternshipResponse[]> response = this.restTemplate.getForEntity("http://localhost:8080/vacancy/internship", InternshipResponse[].class);
        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
            return List.of(response.getBody());
        } else {
            return List.of();
        }
    }
}
