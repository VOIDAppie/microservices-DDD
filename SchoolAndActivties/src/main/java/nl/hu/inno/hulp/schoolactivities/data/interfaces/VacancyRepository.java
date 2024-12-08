package nl.hu.inno.hulp.schoolactivities.data.interfaces;

import nl.hu.inno.hulp.schoolactivities.domain.Vacancy;


import java.util.List;

public interface VacancyRepository {

    List<Vacancy> getVanciesForInternships(List<String> internshipIds);

    List<Vacancy> getAllVacancies();

}
