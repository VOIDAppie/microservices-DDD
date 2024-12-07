package nl.hu.inno.hulp.internship_aprovement_proces.data.dummy_repositories;

import nl.hu.inno.hulp.internship_aprovement_proces.data.external_repositories.InternshipServiceRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.external_entities.Vacancy;
import org.springframework.stereotype.Component;

import java.util.Optional;
@Component
public class DummyVacancyRepository implements InternshipServiceRepository {
    @Override
    public Optional<Vacancy> getVacancyById(String id) {
        return Optional.empty();
    }
}
