package nl.hu.inno.hulp.schoolactivities.data;

import nl.hu.inno.hulp.schoolactivities.data.DTO.InternshipResponse;
import nl.hu.inno.hulp.schoolactivities.data.interfaces.InternshipRepository;
import nl.hu.inno.hulp.schoolactivities.domain.Internship;
import org.springframework.context.annotation.Primary;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.net.ConnectException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Primary
@Component
public class RestInternshipRepository implements InternshipRepository {

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public List<Internship> getAllInternships() {
        try {
            ResponseEntity<InternshipResponse[]> response = restTemplate.getForEntity("http://localhost:8080/vacancy/internship", InternshipResponse[].class);
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null)
            {
                return Arrays.stream(response.getBody())
                        .map(r -> new Internship(
                                r.getId(),
                                r.getName(),
                                r.getDescription(),
                                r.getSchoolId(),
                                r.getStudentId()
                        )).collect(Collectors.toList());
            }
        } catch (RestClientException e) {
            System.out.println("Fout bij het ophalen van de stages: " + e.getMessage());
        }
        return new ArrayList<>();
    }
}
