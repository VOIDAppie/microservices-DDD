package nl.hu.inno.hulp.monoliet.progressOverview.presentation;

import nl.hu.inno.hulp.monoliet.progressOverview.application.ProgressLogService;
import nl.hu.inno.hulp.monoliet.progressOverview.application.dto.NewProgressLog;
import nl.hu.inno.hulp.monoliet.progressOverview.application.dto.UpdatedProgressLog;
import nl.hu.inno.hulp.monoliet.progressOverview.domain.ProgressLog;
import org.springframework.web.bind.annotation.*;

import java.util.List;


//https://stackoverflow.com/questions/20951419/what-are-best-practices-for-rest-nested-resources
@RestController
@RequestMapping("/progress")
public class ProgressLogController {// TODO: add exception handlers
    private ProgressLogService progressLogService;

    public ProgressLogController(ProgressLogService progressLogService) {
        this.progressLogService = progressLogService;
    }

    @GetMapping
    public List<ProgressLog> getProgressLog(@RequestParam Long internship){
        return progressLogService.getProgressWithInternshipId(internship);
    }
    @PostMapping
    public ProgressLog createNewProgressLog(@RequestBody NewProgressLog newProgressLog){//TODO: add validation
        return progressLogService.createNewProgressLog(newProgressLog);
    }
    @PutMapping("{id}")
    public ProgressLog updateProgressLog(@PathVariable Long id, @RequestBody UpdatedProgressLog updatedProgressLog){//TODO: create separate dto
        return progressLogService.updateProgressLogWithId(id, updatedProgressLog);
    }
}
