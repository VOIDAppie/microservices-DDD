package nl.hu.inno.hulp.progressOverview.presentation;

import nl.hu.inno.hulp.progressOverview.application.ReviewerLogService;
import nl.hu.inno.hulp.progressOverview.application.dto.NewProgressReview;
import nl.hu.inno.hulp.progressOverview.domain.ReviewerLog;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("internship/{internshipId}/reviewer-log")
public class ReviewerLogController {
    private ReviewerLogService reviewerLogService;

    public ReviewerLogController(ReviewerLogService reviewerLogService) {
        this.reviewerLogService = reviewerLogService;
    }

    @PostMapping
    public ReviewerLog createNewProgressReview(
            @PathVariable String  internshipId,
            @RequestBody NewProgressReview newProgressReview){
        return this.reviewerLogService.createNewProgressReview(internshipId, newProgressReview);
    }

    @GetMapping("{logId}")
    public ReviewerLog getProgressReviewById(
            @PathVariable String  internshipId,
            @PathVariable String  logId){
        return this.reviewerLogService.getProgressReviewById(internshipId, logId);
    }

    @GetMapping("")
    public List<ReviewerLog> getProgressReviewsByInternship(@PathVariable String  internshipId){
        return this.reviewerLogService.getProgressReviewByInternshipId(internshipId);
    }

//    @GetMapping//https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller/ann-methods/requestparam.html
//    public ProgressReview getProgressReviewsByParameter(@RequestParam MultiValueMap<String, String> params){
//        return this.progressReviewService.getProgressReviewsByParameter(params);
//    }

}
