package nl.hu.inno.hulp.progressOverview.data;

import nl.hu.inno.hulp.progressOverview.domain.ProgressLog;
import nl.hu.inno.hulp.progressOverview.domain.dto.InternshipId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProgressLogRepository extends JpaRepository<ProgressLog, Long> {
    List<ProgressLog> findProgressLogsByInternshipId(InternshipId internshipId);
}
