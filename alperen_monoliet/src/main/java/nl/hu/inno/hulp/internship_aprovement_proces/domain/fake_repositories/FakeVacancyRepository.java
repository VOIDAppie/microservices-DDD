package nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_repositories;

import nl.hu.inno.hulp.internship_aprovement_proces.data.fake_repositories.ReadOnlyInternshipServiceRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities.FakeVacancy;
import org.springframework.stereotype.Component;

import java.util.Optional;
@Component
public class FakeVacancyRepository implements ReadOnlyInternshipServiceRepository {
    @Override
    public Optional<FakeVacancy> getVacancyById(Long id) {
        return Optional.empty();
    }
}
