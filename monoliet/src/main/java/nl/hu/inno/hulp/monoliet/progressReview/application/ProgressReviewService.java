package nl.hu.inno.hulp.monoliet.progressReview.application;

import jakarta.validation.Valid;
import nl.hu.inno.hulp.monoliet.progressOverview.application.ProgressLogService;
import nl.hu.inno.hulp.monoliet.progressReview.application.dto.NewProgressReview;
import nl.hu.inno.hulp.monoliet.progressReview.data.ProgressReviewRepository;
import nl.hu.inno.hulp.monoliet.progressReview.domain.ProgressReview;
import nl.hu.inno.hulp.monoliet.schoolactivities.application.ActivityService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.MultiValueMap;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@Service
@Transactional
public class ProgressReviewService {
    private ProgressReviewRepository progressReviewRepository;
    private ProgressLogService progressLogService;
    private final ActivityService activityService;

    public ProgressReviewService(ProgressReviewRepository progressReviewRepository, ProgressLogService progressLogService, ActivityService activityService) {
        this.progressReviewRepository = progressReviewRepository;
        this.progressLogService = progressLogService;
        this.activityService = activityService;
    }

    public ProgressReview createNewProgressReview(@Valid NewProgressReview newProgressReview) {
        String action = "created_progress_review";
        this.activityService.createActivity(newProgressReview.internId(), action);
      
        if (newProgressReview.ProgressLog()!= null){
            if (progressLogService.doesLogMatchIntern(newProgressReview.ProgressLog(), newProgressReview.internId())){
                ProgressReview progressReview = new ProgressReview(
                        newProgressReview.reviewerID(),
                        newProgressReview.internId(),
                        newProgressReview.internship(),
                        newProgressReview.reviewDate(),
                        newProgressReview.progressStatus(),
                        newProgressReview.reviewDescription(),
                        newProgressReview.ProgressLog()
                );
                return this.progressReviewRepository.save(progressReview);
            } else {
                throw new RuntimeException("inturn doesn't match with Log");
            }
        } else {
            ProgressReview progressReview = new ProgressReview(
                    newProgressReview.reviewerID(),
                    newProgressReview.internId(),
                    newProgressReview.internship(),
                    newProgressReview.reviewDate(),
                    newProgressReview.progressStatus(),
                    newProgressReview.reviewDescription()
            );
            return this.progressReviewRepository.save(progressReview);
        }
    }

    public ProgressReview getProgressReviewById(Long id) {
        Optional<ProgressReview> progressReviewOptional = this.progressReviewRepository.findById(id);
        if(progressReviewOptional.isPresent()){
            Long internId = progressReviewOptional.get().getInternId();
            String action = "get_progress_review";
            this.activityService.createActivity(internId, action);
            return progressReviewOptional.get();
        } else {
            throw new RuntimeException("not found");//TODO : better exceptions
        }
    }

    public List<ProgressReview> getProgressReviewByInternshipId(Long internship) {
        return this.progressReviewRepository.getProgressReviewsByInternship(internship);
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
