package nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_repositories;

import nl.hu.inno.hulp.internship_aprovement_proces.data.fake_repositories.ReadOnlyStudentRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities.FakeStudent;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class FakeStudentRepository implements ReadOnlyStudentRepository {
    @Override
    public Optional<FakeStudent> findStudentById(Long id) {
        return Optional.empty();
    }
}
