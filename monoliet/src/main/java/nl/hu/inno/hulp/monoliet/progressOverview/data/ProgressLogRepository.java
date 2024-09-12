package nl.hu.inno.hulp.monoliet.progressOverview.data;

import nl.hu.inno.hulp.monoliet.progressOverview.domain.ProgressLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProgressLogRepository extends JpaRepository<ProgressLog, Long> {
}
