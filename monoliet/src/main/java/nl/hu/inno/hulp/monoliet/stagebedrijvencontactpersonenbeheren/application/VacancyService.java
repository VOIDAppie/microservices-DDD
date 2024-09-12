package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.application;

import jakarta.transaction.Transactional;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.data.StageRepository;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class VacancyService {
    private StageRepository stageRepository;
}
