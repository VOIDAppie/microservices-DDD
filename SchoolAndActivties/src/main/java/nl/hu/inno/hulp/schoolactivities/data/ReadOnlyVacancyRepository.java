package nl.hu.inno.hulp.schoolactivities.data;

import nl.hu.inno.hulp.schoolactivities.domain.fakeEntities.FakeVacancy;

import java.util.List;

public interface ReadOnlyVacancyRepository {
    List<FakeVacancy> getFilteredVacancies();

}
