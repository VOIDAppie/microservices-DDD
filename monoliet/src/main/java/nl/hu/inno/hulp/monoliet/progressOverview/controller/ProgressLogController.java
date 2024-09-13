package nl.hu.inno.hulp.monoliet.progressOverview.controller;

import nl.hu.inno.hulp.monoliet.progressOverview.service.ProgressLogService;
import org.springframework.stereotype.Controller;

@Controller
public class ProgressLogController {
    private ProgressLogService progressLogService;

    public ProgressLogController(ProgressLogService progressLogService) {
        this.progressLogService = progressLogService;
    }
}
