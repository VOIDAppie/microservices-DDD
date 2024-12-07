package nl.hu.inno.hulp.internship_aprovement_proces.data.restcalls;

import nl.hu.inno.hulp.internship_aprovement_proces.data.external_repositories.StudentRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.external_entities.Student;
import org.springframework.context.annotation.Primary;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@Primary
@Component
public class RestStudentRepository implements StudentRepository {
    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public Optional<Student> findStudentById(String  id) {
        ResponseEntity<Student> response = this.restTemplate.getForEntity("http://localhost:8081/student/" + id, Student.class);
        if (response.getStatusCode().is2xxSuccessful()) {
            return Optional.of(response.getBody());

        } else {
            return Optional.empty();
        }
    }
}
