package nl.hu.inno.hulp.monoliet.progressOverview.application;

import jakarta.validation.Valid;
import nl.hu.inno.hulp.monoliet.progressOverview.application.dto.NewProgressLog;
import nl.hu.inno.hulp.monoliet.progressOverview.application.dto.UpdatedProgressLog;
import nl.hu.inno.hulp.monoliet.progressOverview.data.ProgressLogRepository;
import nl.hu.inno.hulp.monoliet.progressOverview.domain.ProgressLog;
import nl.hu.inno.hulp.monoliet.schoolactivities.application.ActivityService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProgressLogService {
    private ProgressLogRepository progressLogRepository;

    private final ActivityService activityService;

    public ProgressLogService(ProgressLogRepository progressLogRepository, ActivityService activityService) {
        this.progressLogRepository = progressLogRepository;
        this.activityService = activityService;
    }

    public List<ProgressLog> getProgressWithInternshipId(Long intershipId) {
        String action = "viewed_progress_overview";
        this.activityService.createActivity(intershipId, action);
        return progressLogRepository.findProgressLogsByInternship(intershipId);
    }

    public ProgressLog createNewProgressLog(@Valid NewProgressLog newProgressLog) {
        String action = "created_progress_overview";
        this.activityService.createActivity(newProgressLog.internId(), action);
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

    public ProgressLog updateProgressLogWithId(Long id, @Valid UpdatedProgressLog updatedProgressLog) {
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
            String action = "updated_progress_overview";
            this.activityService.createActivity(progressLogOptional.get().getInternId(), action);
            return progressLogRepository.save(oldProgressLog);
        } else {
            throw new RuntimeException("log not found");//TODO: make more specific exceptions
        }
    }

    public boolean doesLogMatchIntern(Long progressLogId, Long internId) {
        Optional<ProgressLog> optionalProgressLog = this.progressLogRepository.findById(progressLogId);
        if (optionalProgressLog.isPresent()){
            ProgressLog progressLog = optionalProgressLog.get();
            return internId.equals(progressLog.getInternId());
        } else {
            return false;
        }
    }
}
