package nl.hu.inno.hulp.monoliet.progressOverview.service;

import nl.hu.inno.hulp.monoliet.progressOverview.data.ProgressLogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ProgressLogService {
    private ProgressLogRepository progressLogRepository;

    public ProgressLogService(ProgressLogRepository progressLogRepository) {
        this.progressLogRepository = progressLogRepository;
    }
}
