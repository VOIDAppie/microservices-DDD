package nl.hu.inno.hulp.schoolactivities.data;

import nl.hu.inno.hulp.schoolactivities.application.DTO.response.DetailledInternshipsOfSchoolResponse;
import nl.hu.inno.hulp.schoolactivities.data.DTO.InternshipResponse;
import nl.hu.inno.hulp.schoolactivities.data.interfaces.InternshipRepository;
import nl.hu.inno.hulp.schoolactivities.domain.Internship;
import org.springframework.context.annotation.Primary;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Value;

import java.net.ConnectException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Primary
@Component
public class RestInternshipRepository implements InternshipRepository {

    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${vacancy.service.base-url}")
    public String vacancySubnet;

    @Override
    public List<Internship> getAllInternships()
    {
        try {
            ResponseEntity<InternshipResponse[]> response = restTemplate.getForEntity(vacancySubnet+"vacancy/internship", InternshipResponse[].class);
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null)
            {
                return Arrays.stream(response.getBody())
                        .map(i -> new Internship(
                                i.getId(),
                                i.getName(),
                                i.getDescription(),
                                i.getSchoolId(),
                                i.getStudentId()
                        ))
                        .collect(Collectors.toList());
            }
        } catch (RestClientException e) {
            System.out.println("Fout bij het ophalen van de stages: " + e.getMessage());
        }
        return new ArrayList<>();
    }

    @Override
    public List<Internship> getAllInternshipsForSchool(Long schoolId) {
        return this.getAllInternships().stream()
                .filter(i -> i.getSchoolId().equals(schoolId))
                .map(i -> new Internship(
                        i.getId(),
                        i.getName(),
                        i.getDescription(),
                        i.getSchoolId(),
                        i.getStudentId()
                ))
                .collect(Collectors.toList());
    }
}
