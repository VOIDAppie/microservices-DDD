package nl.hu.inno.hulp.monoliet.progressReview.presentation;

import nl.hu.inno.hulp.monoliet.progressReview.application.ProgressReviewService;
import nl.hu.inno.hulp.monoliet.progressReview.application.dto.NewProgressReview;
import nl.hu.inno.hulp.monoliet.progressReview.domain.ProgressReview;
import org.springframework.stereotype.Controller;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("progress-review")
public class ProgressReviewController {
    private ProgressReviewService progressReviewService;

    public ProgressReviewController(ProgressReviewService progressReviewService) {
        this.progressReviewService = progressReviewService;
    }

    @PostMapping
    public ProgressReview createNewProgressReview(@RequestBody NewProgressReview newProgressReview){
        return this.progressReviewService.createNewProgressReview(newProgressReview);
    }

    @GetMapping("{id}")
    public ProgressReview getProgressReviewById(@PathVariable Long id){
        return this.progressReviewService.getProgressReviewById(id);
    }

    @GetMapping("")
    public List<ProgressReview> getProgressReviewsByInternship(@RequestParam Long internship){
        return this.progressReviewService.getProgressReviewByInternshipId(internship);
    }

//    @GetMapping//https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-controller/ann-methods/requestparam.html
//    public ProgressReview getProgressReviewsByParameter(@RequestParam MultiValueMap<String, String> params){
//        return this.progressReviewService.getProgressReviewsByParameter(params);
//    }

}
