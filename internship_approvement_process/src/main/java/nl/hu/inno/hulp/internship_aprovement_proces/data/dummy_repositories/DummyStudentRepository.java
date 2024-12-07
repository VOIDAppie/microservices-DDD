package nl.hu.inno.hulp.internship_aprovement_proces.data.dummy_repositories;

import nl.hu.inno.hulp.internship_aprovement_proces.data.external_repositories.StudentRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.external_entities.Student;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class DummyStudentRepository implements StudentRepository {
    @Override
    public Optional<Student> findStudentById(String id) {
        return Optional.empty();
    }
}
