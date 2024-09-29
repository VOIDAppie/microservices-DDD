package nl.hu.inno.hulp.internship_aprovement_proces.data.fake_repositories;

import nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities.FakeActivityResponse;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities.FakeInternshipResponse;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities.FakeVacancy;

import java.util.Optional;

public interface ReadOnlyInternshipServiceRepository {
    Optional<FakeInternshipResponse> getInternshipById(Long internshipId);
}
