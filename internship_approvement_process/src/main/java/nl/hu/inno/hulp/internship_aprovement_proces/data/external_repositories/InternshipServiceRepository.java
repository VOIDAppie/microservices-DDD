package nl.hu.inno.hulp.internship_aprovement_proces.data.external_repositories;


import nl.hu.inno.hulp.internship_aprovement_proces.domain.external_entities.Vacancy;

import java.util.Optional;

public interface InternshipServiceRepository {
    Optional<Vacancy> getVacancyById(String  vacancyId);
}
