package nl.hu.inno.hulp.monoliet.progressOverview.application;

import nl.hu.inno.hulp.monoliet.progressOverview.application.dto.NewProgressLog;
import nl.hu.inno.hulp.monoliet.progressOverview.data.ProgressLogRepository;
import nl.hu.inno.hulp.monoliet.progressOverview.domain.ProgressLog;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProgressLogService {
    private ProgressLogRepository progressLogRepository;

    public ProgressLogService(ProgressLogRepository progressLogRepository) {
        this.progressLogRepository = progressLogRepository;
    }

    public List<ProgressLog> getProgressWithInternshipId(Long intershipId) {
        return progressLogRepository.findProgressLogsByInternship(intershipId);
    }

    public ProgressLog createNewProgressLog(NewProgressLog newProgressLog) {
        if(true){//TODO check with other service if internship is valid
            ProgressLog progressLog = new ProgressLog(
                    newProgressLog.internId(),
                    newProgressLog.internship(),
                    newProgressLog.logDate(),
                    newProgressLog.internLog(),
                    newProgressLog.hoursSpent()
            );
            return progressLogRepository.save(progressLog);
        } else {
            throw new RuntimeException("invalid internship");//TODO: make more specific exceptions
        }

    }
}
