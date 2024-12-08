package nl.hu.inno.hulp.progressOverview.application;

import jakarta.validation.Valid;
import nl.hu.inno.hulp.progressOverview.application.dto.NewProgressReview;
import nl.hu.inno.hulp.progressOverview.application.exception.InternLogNotFound;
import nl.hu.inno.hulp.progressOverview.application.exception.InternshipNotFound;
import nl.hu.inno.hulp.progressOverview.application.exception.ReviewerLogNotFound;
import nl.hu.inno.hulp.progressOverview.data.ActivityService;
import nl.hu.inno.hulp.progressOverview.domain.InternLog;
import nl.hu.inno.hulp.progressOverview.domain.Internship;
import nl.hu.inno.hulp.progressOverview.domain.ReviewerLog;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ReviewerLogService {
    private InternshipService internshipService;
    private final ActivityService activityService;

    public ReviewerLogService(InternshipService internshipService, ActivityService activityService) {
        this.internshipService = internshipService;
        this.activityService = activityService;
    }

    public ReviewerLog createNewProgressReview(String  internshipId, @Valid NewProgressReview newProgressReview) {
        Optional<Internship> internshipOptional = this.internshipService.getInternshipById(internshipId);

        if (internshipOptional.isPresent()) {
            Internship internship = internshipOptional.get();

            String action = "created_progress_review";
            this.activityService.shareLogActivity(internship.getInternshipId(), action);

            if (newProgressReview.ProgressLog()!= null){
                List<InternLog> internLogs = internship.getInternLogs();
                Optional<InternLog> internLogOptional = internLogs.stream()
                        .filter(
                                internLog -> internLog.getId().equals(newProgressReview.ProgressLog())
                        ).findFirst();

                if (internLogOptional.isPresent()){
                    ReviewerLog reviewerLog = new ReviewerLog(
                            newProgressReview.reviewerID(),
                            newProgressReview.reviewDate(),
                            newProgressReview.progressStatus(),
                            newProgressReview.reviewDescription(),
                            internLogOptional.get()
                    );

                    internship.addReviewerLog(reviewerLog);
                    this.internshipService.save(internship);

                    return internship.getReviewerLogs().stream()
                            .filter(presentLog -> presentLog.equals(reviewerLog))
                            .findFirst()
                            .get();
                } else {
                    throw new InternLogNotFound("intern log doesn't match with Intern");
                }
            } else {
                ReviewerLog reviewerLog = new ReviewerLog(
                        newProgressReview.reviewerID(),
                        newProgressReview.reviewDate(),
                        newProgressReview.progressStatus(),
                        newProgressReview.reviewDescription()
                );

                internship.addReviewerLog(reviewerLog);
                internship = this.internshipService.save(internship);

                return internship.getReviewerLogs().stream()
                        .filter(presentLog -> presentLog.equals(reviewerLog))
                        .findFirst()
                        .get();
            }
        } else {
            throw new InternshipNotFound("internship not found");
        }
    }

    public ReviewerLog getProgressReviewById(String  internshipId, String  logId) {
        Optional<Internship> internshipOptional = this.internshipService.getInternshipById(internshipId);

        if (internshipOptional.isPresent()) {
            Internship internship = internshipOptional.get();

            Optional<ReviewerLog> progressReviewOptional = internship.getReviewerLogById(logId);
            if(progressReviewOptional.isPresent()){
                String  internId = internship.getInternId();
                String action = "get_progress_review";
                this.activityService.shareLogActivity(internId, action);
                return progressReviewOptional.get();
            } else {
                throw new ReviewerLogNotFound("reviewer log not found");
            }
        } else {
            throw new InternshipNotFound("Internship not found");
        }
    }

    public List<ReviewerLog> getProgressReviewByInternshipId(String  internshipId) {
        Optional<Internship> internshipOptional = this.internshipService.getInternshipById(internshipId);

        if (internshipOptional.isPresent()){
            return internshipOptional.get().getReviewerLogs();
        } else {
            throw new InternshipNotFound("Internship not found");
        }
    }

}
