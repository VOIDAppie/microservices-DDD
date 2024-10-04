package nl.hu.inno.hulp.progressOverview.application;

import jakarta.validation.Valid;
import nl.hu.inno.hulp.progressOverview.application.dto.NewProgressLog;
import nl.hu.inno.hulp.progressOverview.application.dto.UpdatedProgressLog;
import nl.hu.inno.hulp.progressOverview.data.ActivityService;
import nl.hu.inno.hulp.progressOverview.data.InternshipExternalService;
import nl.hu.inno.hulp.progressOverview.data.InternShipLocalRepository;
import nl.hu.inno.hulp.progressOverview.domain.InternLog;
import nl.hu.inno.hulp.progressOverview.domain.Internship;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class InternLogService {
    private InternShipLocalRepository internShipLocalRepository;

    private InternshipExternalService internshipExternalService;
    private final ActivityService activityService;

    public InternLogService(InternShipLocalRepository internShipLocalRepository, InternshipExternalService internshipExternalService, ActivityService activityService) {
        this.internShipLocalRepository = internShipLocalRepository;
        this.internshipExternalService = internshipExternalService;
        this.activityService = activityService;
    }

    public List<InternLog> getProgressWithInternshipId(Long internshipId) {
        Optional<Internship> optionalInternship = this.internShipLocalRepository.findAll()
                .stream()
                .filter(
                        internship -> internship.getInternshipId().equals(internshipId)
                ).findFirst();

        if (optionalInternship.isPresent()){
            String action = "viewed_progress_overview";
            this.activityService.createActivity(internshipId, action);

            return optionalInternship.get().getInternLogs();

        } else if (this.doesInternshipExistExternal(internshipId)){
            String action = "viewed_progress_overview";
            this.activityService.createActivity(internshipId, action);

            Optional<Internship> optionalInternshipExternal = this.internshipExternalService.getInternshipById(internshipId);
            Internship internship = this.internShipLocalRepository.save(optionalInternshipExternal.get());

            return internship.getInternLogs();//this will always be empty
        } else {
            throw new RuntimeException("Internship does not exist");
        }
    }

    public InternLog createNewProgressLog(Long internshipId, @Valid NewProgressLog newProgressLog) {
        String action = "created_progress_overview";
        this.activityService.createActivity(newProgressLog.internId(), action);

        Optional<Internship> internshipOptional = this.getInternshipById(internshipId);

        if(internshipOptional.isPresent()){
            InternLog internLog = new InternLog(
                    newProgressLog.logDate(),
                    newProgressLog.internLog(),
                    newProgressLog.hoursSpent()
            );

            Internship internship = internshipOptional.get();

            internship.addInternLog(internLog);
            internship = internShipLocalRepository.save(internship);

            return internship.getInternLogs().stream()
                    .filter(presentLog -> presentLog.equals(internLog))
                    .findFirst()
                    .get();
        } else {
            throw new RuntimeException("invalid internship");//TODO: make more specific exceptions
        }

    }

    private Optional<Internship> getInternshipById(Long internshipId) {
        List<Internship> internships = internshipExternalService.getAllInternships();

        return internships.stream()
                .filter(
                        internship -> internship.getInternshipId().equals(internshipId)
                ).findFirst();
    }

    public InternLog updateProgressLogWithId(Long internshipId, Long logId, @Valid UpdatedProgressLog updatedProgressLog) {
        Optional<Internship> internshipOptional = this.getInternshipById(internshipId);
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
                this.activityService.createActivity(
                        internship.getInternId(),
                        action
                );

                internship = internShipLocalRepository.save(internship);
                return internship.getInternLogById(logId).get();
            } else {
                throw new RuntimeException("log not found");//TODO: make more specific exceptions
            }

        } else {
            //There is not a check for the existence of the internship because,
            //a log can only exist if the database knows the internship.
            //Therefore, there cannot be an internLog to update
            throw new RuntimeException("internship has no logs or doesn't exist");//TODO: make more specific exceptions
        }

    }

    private List<Internship> getLocalInternship(){
        return internShipLocalRepository.findAll();
    }

    private boolean doesInternshipExistExternal(Long internshipId){
        Optional<Internship> optionalInternship = this.internshipExternalService
                .getAllInternships()
                .stream()
                .filter(
                        internship -> internship.getInternshipId().equals(internshipId)
                ).findFirst();
        return optionalInternship.isPresent();
    }
}
