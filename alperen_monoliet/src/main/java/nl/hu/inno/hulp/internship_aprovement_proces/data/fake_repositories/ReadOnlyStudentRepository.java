package nl.hu.inno.hulp.internship_aprovement_proces.data.fake_repositories;

import nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities.FakeStudent;

import java.util.Optional;

public interface ReadOnlyStudentRepository {

    Optional<FakeStudent> findStudentById(Long id);


}
