package nl.hu.inno.hulp.schoolactivities;

import nl.hu.inno.hulp.schoolactivities.domain.fakeEntities.FakeInternship;

import java.util.List;

public interface ReadOnlyInternShipRepository {

    List<FakeInternship> findInternshipsBySchool(Long id);

}
