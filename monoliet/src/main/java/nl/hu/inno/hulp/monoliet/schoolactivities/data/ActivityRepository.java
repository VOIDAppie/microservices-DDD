package nl.hu.inno.hulp.monoliet.schoolactivities.data;

import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Activity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActivityRepository extends JpaRepository<Activity, Long> {
}
