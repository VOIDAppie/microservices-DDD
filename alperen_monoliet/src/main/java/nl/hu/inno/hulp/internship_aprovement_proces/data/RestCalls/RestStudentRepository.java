package nl.hu.inno.hulp.internship_aprovement_proces.data.RestCalls;

import nl.hu.inno.hulp.internship_aprovement_proces.data.fake_repositories.ReadOnlyStudentRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities.FakeStudent;
import org.springframework.context.annotation.Primary;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@Primary
@Component
public class RestStudentRepository implements ReadOnlyStudentRepository {
    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public Optional<FakeStudent> findStudentById(Long id) {
        ResponseEntity<FakeStudent> response = this.restTemplate.getForEntity("http://localhost:8081/student/" + id, FakeStudent.class);
        if (response.getStatusCode().is2xxSuccessful()) {
            FakeStudent finalStudent = response.getBody();
            finalStudent.setId(id);
            return Optional.of(finalStudent);

        } else {
            return Optional.empty();
        }
    }
}
