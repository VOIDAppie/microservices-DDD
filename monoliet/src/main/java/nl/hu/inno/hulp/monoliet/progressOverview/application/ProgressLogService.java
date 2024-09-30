package nl.hu.inno.hulp.monoliet.progressOverview.application;

import jakarta.validation.Valid;
import nl.hu.inno.hulp.monoliet.Vacancies.application.InternshipService;
import nl.hu.inno.hulp.monoliet.Vacancies.domain.Internship;
import nl.hu.inno.hulp.monoliet.progressOverview.application.dto.NewProgressLog;
import nl.hu.inno.hulp.monoliet.progressOverview.application.dto.UpdatedProgressLog;
import nl.hu.inno.hulp.monoliet.progressOverview.data.ProgressLogRepository;
import nl.hu.inno.hulp.monoliet.progressOverview.domain.ProgressLog;
import nl.hu.inno.hulp.monoliet.progressOverview.domain.dto.InternshipId;
import nl.hu.inno.hulp.monoliet.schoolactivities.application.ActivityService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProgressLogService {
    private ProgressLogRepository progressLogRepository;

    private InternshipService internshipService;
    private final ActivityService activityService;

    public ProgressLogService(ProgressLogRepository progressLogRepository, InternshipService internshipService, ActivityService activityService) {
        this.progressLogRepository = progressLogRepository;
        this.internshipService = internshipService;
        this.activityService = activityService;
    }

    public List<ProgressLog> getProgressWithInternshipId(Long intershipId) {
        List<ProgressLog> progressLogs = progressLogRepository.findAll()
                .stream()
                .filter(
                        progressLog -> progressLog.getInternshipId().internshipId().equals(intershipId)
                ).toList();

        String action = "viewed_progress_overview";
        this.activityService.createActivity(intershipId, action);
        return progressLogs;
    }

    public ProgressLog createNewProgressLog(@Valid NewProgressLog newProgressLog) {
        String action = "created_progress_overview";
        this.activityService.createActivity(newProgressLog.internId(), action);

        Optional<InternshipId> internshipIdOptional = this.getInternshipById(newProgressLog.internship());

        if(internshipIdOptional.isPresent()){
            ProgressLog progressLog = new ProgressLog(
                    internshipIdOptional.get(),
                    newProgressLog.logDate(),
                    newProgressLog.internLog(),
                    newProgressLog.hoursSpent()
            );
            return progressLogRepository.save(progressLog);
        } else {
            throw new RuntimeException("invalid internship");//TODO: make more specific exceptions
        }

    }

    private Optional<InternshipId> getInternshipById(Long internshipId) {
        List<Internship> internships = internshipService.getAllInternships();

        Optional<Internship> internshipOptional = internships.stream()
                .filter(
                        internship -> internship.getId().equals(internshipId)
                ).findFirst();
        return internshipOptional.map(internship -> new InternshipId(internship.getId(), internship.getStudentId()));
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
            this.activityService.createActivity(
                    progressLogOptional.get().getInternshipId().StudentId(),
                    action
            );

            return progressLogRepository.save(oldProgressLog);
        } else {
            throw new RuntimeException("log not found");//TODO: make more specific exceptions
        }
    }

    public boolean doesLogMatchInternship(Long progressLog, Long internship) {
        Optional<ProgressLog> progressLogOptional = findProgressLogById(progressLog);
        if (progressLogOptional.isPresent()){
            return internship.equals(
                    progressLogOptional.get().getInternshipId().internshipId()
            );
        } else {
            return false;
        }
    }
}
