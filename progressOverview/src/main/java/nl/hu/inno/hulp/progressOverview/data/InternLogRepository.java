package nl.hu.inno.hulp.progressOverview.data;

import nl.hu.inno.hulp.progressOverview.domain.InternLog;
import nl.hu.inno.hulp.progressOverview.domain.Internship;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InternLogRepository extends JpaRepository<InternLog, Long> {
    List<InternLog> findInternLogByInternship(Internship internship);
}
