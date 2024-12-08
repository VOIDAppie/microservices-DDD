package nl.hu.inno.hulp.progressOverview.application;

import jakarta.validation.Valid;
import nl.hu.inno.hulp.progressOverview.application.dto.NewProgressLog;
import nl.hu.inno.hulp.progressOverview.application.dto.UpdatedProgressLog;
import nl.hu.inno.hulp.progressOverview.application.exception.InternLogNotFound;
import nl.hu.inno.hulp.progressOverview.application.exception.InternshipNotFound;
import nl.hu.inno.hulp.progressOverview.data.ActivityService;
import nl.hu.inno.hulp.progressOverview.domain.InternLog;
import nl.hu.inno.hulp.progressOverview.domain.Internship;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class InternLogService {
    private InternshipService internshipService;
    private final ActivityService activityService;

    public InternLogService(InternshipService internshipService, ActivityService activityService) {
        this.internshipService = internshipService;
        this.activityService = activityService;
    }

    public List<InternLog> getProgressWithInternshipId(String  internshipId) {
        Optional<Internship> optionalInternship = this.internshipService.getInternshipById(internshipId);

        if (optionalInternship.isPresent()){
            String action = "viewed_progress_overview";
            this.activityService.shareLogActivity(internshipId, action);

            return optionalInternship.get().getInternLogs();
        } else {
            throw new InternshipNotFound("Internship not found");
        }
    }

    public InternLog createNewProgressLog(String  internshipId, @Valid NewProgressLog newProgressLog) {
        Optional<Internship> internshipOptional = this.internshipService.getInternshipById(internshipId);

        if(internshipOptional.isPresent()){
            InternLog internLog = new InternLog(
                    newProgressLog.logDate(),
                    newProgressLog.internLog(),
                    newProgressLog.hoursSpent()
            );

            Internship internship = internshipOptional.get();

            String action = "created_progress_overview";
            this.activityService.shareLogActivity(internship.getInternId(), action);

            internship.addInternLog(internLog);
            internship = this.internshipService.save(internship);

            return internship.getInternLogs().stream()
                    .filter(presentLog -> presentLog.equals(internLog))
                    .findFirst()
                    .get();
        } else {
            throw new InternshipNotFound("internship not found");
        }

    }

    public InternLog updateProgressLogWithId(String  internshipId, String  logId, @Valid UpdatedProgressLog updatedProgressLog) {
        Optional<Internship> internshipOptional = this.internshipService.getInternshipById(internshipId);

        if (internshipOptional.isPresent()){
            Internship internship = internshipOptional.get();
            Optional<InternLog> progressLogOptional = internship.getInternLogById(logId);

            if (progressLogOptional.isPresent()){
                InternLog oldInternLog = progressLogOptional.get();
                if (updatedProgressLog.logDate() != null){
                    oldInternLog.overwriteDate(updatedProgressLog.logDate());
                }
                if (updatedProgressLog.internLog() != null){
                    oldInternLog.overwriteLog(updatedProgressLog.internLog());
                }
                if (updatedProgressLog.hoursSpent() != null){
                    oldInternLog.overwriteHoursSpent(updatedProgressLog.hoursSpent());
                }

                String action = "updated_progress_overview";
                this.activityService.shareLogActivity(
                        internship.getInternId(),
                        action
                );

                internship = this.internshipService.save(internship);
                return internship.getInternLogById(logId).get();
            } else {
                throw new InternLogNotFound("log not found");
            }

        } else {
            throw new InternshipNotFound("internship not found");
        }

    }
}
