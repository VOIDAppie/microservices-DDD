package nl.hu.inno.hulp.progressOverview.presentation;

import jakarta.validation.Valid;
import nl.hu.inno.hulp.progressOverview.application.InternLogService;
import nl.hu.inno.hulp.progressOverview.application.dto.NewProgressLog;
import nl.hu.inno.hulp.progressOverview.application.dto.UpdatedProgressLog;
import nl.hu.inno.hulp.progressOverview.domain.InternLog;
import org.springframework.web.bind.annotation.*;

import java.util.List;


//https://stackoverflow.com/questions/20951419/what-are-best-practices-for-rest-nested-resources
@RestController
@RequestMapping("internship/{internshipId}/intern-log")
public class InternLogController {
    private InternLogService internLogService;

    public InternLogController(InternLogService internLogService) {
        this.internLogService = internLogService;
    }

    @GetMapping
    public List<InternLog> getInternLogs(@PathVariable String  internshipId){
        return internLogService.getProgressWithInternshipId(internshipId);
    }

    @PostMapping("")
    public InternLog createNewInternLog(
            @PathVariable String  internshipId,
            @RequestBody @Valid NewProgressLog newProgressLog
    ){
        return internLogService.createNewProgressLog(internshipId, newProgressLog);
    }

    @PutMapping("/{logId}")
    public InternLog updateInternLog(
            @PathVariable String  internshipId,
            @PathVariable String  logId,
            @RequestBody @Valid UpdatedProgressLog updatedProgressLog
    ){
        return internLogService.updateProgressLogWithId(internshipId, logId, updatedProgressLog);
    }
}
