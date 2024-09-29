package nl.hu.inno.hulp.internship_aprovement_proces.data.fake_repositories;

import nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities.FakeActivityResponse;

import java.util.Optional;

public interface ReadOnlyActivityServiceRepository {
     Optional<FakeActivityResponse> createActivity(Long studentId, String action);
}
