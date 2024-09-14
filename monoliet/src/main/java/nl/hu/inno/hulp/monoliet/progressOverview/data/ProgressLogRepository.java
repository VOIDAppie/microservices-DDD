package nl.hu.inno.hulp.monoliet.progressOverview.data;

import nl.hu.inno.hulp.monoliet.progressOverview.domain.ProgressLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProgressLogRepository extends JpaRepository<ProgressLog, Long> {
    List<ProgressLog> findProgressLogsByInternship(Long internshipId);
}
