package nl.hu.inno.hulp.progressOverview.application;

import jakarta.validation.Valid;
import nl.hu.inno.hulp.progressOverview.application.dto.NewProgressLog;
import nl.hu.inno.hulp.progressOverview.application.dto.UpdatedProgressLog;
import nl.hu.inno.hulp.progressOverview.data.ActivityService;
import nl.hu.inno.hulp.progressOverview.data.InternshipService;
import nl.hu.inno.hulp.progressOverview.data.InternLogRepository;
import nl.hu.inno.hulp.progressOverview.data.dto.InternshipResponse;
import nl.hu.inno.hulp.progressOverview.domain.InternLog;
import nl.hu.inno.hulp.progressOverview.domain.Internship;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class InternLogService {
    private InternLogRepository internLogRepository;

    private InternshipService internshipService;
    private final ActivityService activityService;

    public InternLogService(InternLogRepository internLogRepository, InternshipService internshipService, ActivityService activityService) {
        this.internLogRepository = internLogRepository;
        this.internshipService = internshipService;
        this.activityService = activityService;
    }

    public List<InternLog> getProgressWithInternshipId(Long internshipId) {
        List<InternLog> internLogs = internLogRepository.findAll()
                .stream()
                .filter(
                        internLog -> internLog.getInternshipId().getInternshipId().equals(internshipId)
                ).toList();

        String action = "viewed_progress_overview";
        this.activityService.createActivity(internshipId, action);
        return internLogs;
    }

    public InternLog createNewProgressLog(Long internshipId, @Valid NewProgressLog newProgressLog) {
        String action = "created_progress_overview";
        this.activityService.createActivity(newProgressLog.internId(), action);

        Optional<Internship> internshipIdOptional = this.getInternshipById(internshipId);

        if(internshipIdOptional.isPresent()){
            InternLog internLog = new InternLog(
                    internshipIdOptional.get(),
                    newProgressLog.logDate(),
                    newProgressLog.internLog(),
                    newProgressLog.hoursSpent()
            );
            return internLogRepository.save(internLog);
        } else {
            throw new RuntimeException("invalid internship");//TODO: make more specific exceptions
        }

    }

    private Optional<Internship> getInternshipById(Long internshipId) {
        List<InternshipResponse> internshipResponses = internshipService.getAllInternships();

        Optional<InternshipResponse> internshipOptional = internshipResponses.stream()
                .filter(
                        internshipResponse -> internshipResponse.getId().equals(internshipId)
                ).findFirst();
        return internshipOptional.map(internshipResponse -> new Internship(internshipResponse.getId(), internshipResponse.getStudentId()));
    }

    private Optional<InternLog> findProgressLogById(Long id) {
        return internLogRepository.findById(id);
    }

    public InternLog updateProgressLogWithId(Long internshipId, Long logId, @Valid UpdatedProgressLog updatedProgressLog) {
        Optional<InternLog> progressLogOptional = findProgressLogById(logId);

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
            this.activityService.createActivity(
                    progressLogOptional.get().getInternshipId().getInternId(),
                    action
            );

            return internLogRepository.save(oldInternLog);
        } else {
            throw new RuntimeException("log not found");//TODO: make more specific exceptions
        }
    }

    public boolean doesLogMatchInternship(Long progressLog, Long internship) {
        Optional<InternLog> progressLogOptional = findProgressLogById(progressLog);
        if (progressLogOptional.isPresent()){
            return internship.equals(
                    progressLogOptional.get().getInternshipId().getInternshipId()
            );
        } else {
            return false;
        }
    }
}
