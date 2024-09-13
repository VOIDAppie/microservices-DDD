package nl.hu.inno.hulp.monoliet.progressOverview.presentation;

import nl.hu.inno.hulp.monoliet.progressOverview.application.ProgressLogService;
import org.springframework.web.bind.annotation.RestController;

@RestController("/progress")
public class ProgressLogController {
    private ProgressLogService progressLogService;

    public ProgressLogController(ProgressLogService progressLogService) {
        this.progressLogService = progressLogService;
    }
}
