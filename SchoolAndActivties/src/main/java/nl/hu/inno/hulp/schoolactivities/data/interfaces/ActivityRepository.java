package nl.hu.inno.hulp.schoolactivities.data.interfaces;


import nl.hu.inno.hulp.schoolactivities.domain.Activity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActivityRepository extends JpaRepository<Activity, Long> {
}
