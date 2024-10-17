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

    public ReviewerLog createNewProgressReview(Long internshipId, @Valid NewProgressReview newProgressReview) {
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

    public ReviewerLog getProgressReviewById(Long internshipId, Long logId) {
        Optional<Internship> internshipOptional = this.internshipService.getInternshipById(internshipId);

        if (internshipOptional.isPresent()) {
            Internship internship = internshipOptional.get();

            Optional<ReviewerLog> progressReviewOptional = internship.getReviewerLogById(logId);
            if(progressReviewOptional.isPresent()){
                Long internId = internship.getInternId();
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

    public List<ReviewerLog> getProgressReviewByInternshipId(Long internshipId) {
        Optional<Internship> internshipOptional = this.internshipService.getInternshipById(internshipId);

        if (internshipOptional.isPresent()){
            return internshipOptional.get().getReviewerLogs();
        } else {
            throw new InternshipNotFound("Internship not found");
        }
    }


//    public ProgressReview getProgressReviewsByParameter(MultiValueMap<String, String> params) {
//        /*
//        TODO: optimize this with example
//        https://stackoverflow.com/questions/69687817/how-to-have-filtering-of-multiple-parameters-passed-as-requestparams-in-spring-d
//        https://docs.spring.io/spring-data/commons/docs/current/api/org/springframework/data/domain/Example.html
//         */
//        Stream<ProgressReview> progressReviewList = this.progressReviewRepository.findAll().stream();
//
//        params.forEach();
//
//    }
}
