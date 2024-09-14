package nl.hu.inno.hulp.monoliet.progressOverview.application;

import nl.hu.inno.hulp.monoliet.progressOverview.application.dto.NewProgressLog;
import nl.hu.inno.hulp.monoliet.progressOverview.application.dto.UpdatedProgressLog;
import nl.hu.inno.hulp.monoliet.progressOverview.data.ProgressLogRepository;
import nl.hu.inno.hulp.monoliet.progressOverview.domain.ProgressLog;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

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

    private Optional<ProgressLog> findProgressLogById(Long id) {
        return progressLogRepository.findById(id);
    }

    public ProgressLog updateProgressLogWithId(Long id, UpdatedProgressLog updatedProgressLog) {//TODO: add more checks
        Optional<ProgressLog> progressLogOptional = findProgressLogById(id);
        if (progressLogOptional.isPresent()){
            ProgressLog oldProgressLog = progressLogOptional.get();
            if (updatedProgressLog.logDate() != null){
                oldProgressLog.overwriteDate(updatedProgressLog.logDate());
            }
            if (updatedProgressLog.internLog() != null){
                oldProgressLog.overwriteLog(updatedProgressLog.internLog());
            }
            if (updatedProgressLog.hoursSpent() != null){
                oldProgressLog.overwriteHoursSpent(updatedProgressLog.hoursSpent());
            }

            return progressLogRepository.save(oldProgressLog);
        } else {
            throw new RuntimeException("log not found");//TODO: make more specific exceptions
        }
    }
}
