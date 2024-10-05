package nl.hu.inno.hulp.data.readOnly;

import nl.hu.inno.hulp.data.readOnly.DTO.StudentDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Objects;

@Component
public class ReadOnlyStudentRepository {

    private RestTemplate restTemplate = new RestTemplate();

    public StudentDTO findStudentById(Long studentId) {
        ResponseEntity<StudentDTO> response = restTemplate.getForEntity("http://localhost:8081/student/" + studentId, StudentDTO.class);
        return Objects.requireNonNull(response.getBody());
    }

}
