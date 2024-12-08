package nl.hu.inno.hulp.progressOverview.data;

import nl.hu.inno.hulp.progressOverview.data.dto.InternshipResponse;
import nl.hu.inno.hulp.progressOverview.domain.Internship;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Primary
@Component
public class InternshipExternalServiceRest implements InternshipExternalService {
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${progressOverview.internship.service.host}")
    private String host;

    @Value("${progressOverview.internship.service.port}")
    private String port;

    @Override
    public List<Internship> getAllInternships() {
        ResponseEntity<InternshipResponse[]> response = this.restTemplate.getForEntity(host + port + "/vacancy/internship", InternshipResponse[].class);
        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
            return Arrays.stream(response.getBody())
                    .map(internshipResponse ->
                            new Internship(internshipResponse.getId(), internshipResponse.getStudentId())
                    ).toList();
        } else {
            return List.of();
        }
    }

    @Override
    public Optional<Internship> getInternshipById(String internshipId) {
        ResponseEntity<InternshipResponse[]> response = this.restTemplate.getForEntity("http://localhost:8080/vacancy/internship", InternshipResponse[].class);
        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
            return Arrays.stream(response.getBody())
                    .filter(internshipResponse -> internshipResponse.getId().equals(internshipId))
                    .map(internshipResponse ->
                            new Internship(internshipResponse.getId(), internshipResponse.getStudentId())
                    ).findFirst();
        } else {
            return Optional.empty();
        }
    }
}
