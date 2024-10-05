package nl.hu.inno.hulp.data.readOnly;

import nl.hu.inno.hulp.application.DTO.Student;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Objects;

@Component
public class ReadOnlyStudentRepository {

    private RestTemplate restTemplate = new RestTemplate();

    public Student findStudentById(Long studentId) {
        ResponseEntity<Student> response = restTemplate.getForEntity("http://localhost:8081/student/" + studentId, Student.class, studentId);
        return Objects.requireNonNull(response.getBody());
    }

}
