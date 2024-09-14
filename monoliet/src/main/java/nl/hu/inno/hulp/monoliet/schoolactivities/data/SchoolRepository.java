package nl.hu.inno.hulp.monoliet.schoolactivities.data;

import nl.hu.inno.hulp.monoliet.schoolactivities.domain.School;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SchoolRepository extends JpaRepository<School, Long> {
}
