package nl.hu.inno.hulp.schoolactivities.data;

import nl.hu.inno.hulp.schoolactivities.domain.fakeEntities.FakeInternship;

import java.util.List;

public interface ReadOnlyInternShipRepository {

    List<FakeInternship> findBySchool(Long id);

}
