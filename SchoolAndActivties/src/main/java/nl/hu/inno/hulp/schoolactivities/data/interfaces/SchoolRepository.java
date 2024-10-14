package nl.hu.inno.hulp.schoolactivities.data.interfaces;


import nl.hu.inno.hulp.schoolactivities.domain.School;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SchoolRepository extends JpaRepository<School, Long> {
}
