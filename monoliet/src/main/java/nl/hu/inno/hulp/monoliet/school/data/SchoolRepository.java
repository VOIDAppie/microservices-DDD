package nl.hu.inno.hulp.monoliet.school.data;

import nl.hu.inno.hulp.monoliet.school.domain.School;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SchoolRepository extends JpaRepository<School, Long> {
}
