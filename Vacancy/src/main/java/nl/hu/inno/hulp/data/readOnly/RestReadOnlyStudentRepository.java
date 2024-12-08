package nl.hu.inno.hulp.data.readOnly;

import nl.hu.inno.hulp.data.readOnly.DTO.StudentDTO;
import nl.hu.inno.hulp.data.readOnly.interfaces.ReadOnlyStudentRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.Objects;

@Component
public class RestReadOnlyStudentRepository implements ReadOnlyStudentRepository {

    private RestTemplate restTemplate = new RestTemplate();

    @Value("${student.service.base-url}")
    private String BaseURL;

    @Override
    public StudentDTO findStudentById(String studentId) {
        try {
            ResponseEntity<StudentDTO> response = restTemplate.getForEntity(BaseURL+"/student/" + studentId, StudentDTO.class);
            System.out.println(response.getBody());
            return Objects.requireNonNull(response.getBody());
        } catch (RestClientException restClientException) {
            System.out.println("exception" + restClientException.getMessage());
            return null;
        }
    }

}
