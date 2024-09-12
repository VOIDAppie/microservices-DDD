package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.application;

import jakarta.transaction.Transactional;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.data.StageRepository;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Adress;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.ContactPersoon;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Stage;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.StageBedrijf;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class VacancyService {
    private StageRepository stageRepository;

    public VacancyService(StageRepository stageRepository) {
        this.stageRepository = stageRepository;
    }

    public StageBedrijf createStageBedrijf(String name) {
        StageBedrijf stageBedrijf = new StageBedrijf();
        stageBedrijf.createBedrijf(name);
        return stageRepository.save(stageBedrijf);
    }

    public StageBedrijf createAdress(String streetName, int streetNumber,
                               String city, String country, String postcode, Long stageBedrijfId) {

        Adress adress = new Adress(streetName, streetNumber, city, country, postcode);

        Optional<StageBedrijf> stageBedrijfOptional = getStageBedrijfById(stageBedrijfId);
        StageBedrijf stageBedrijf = stageBedrijfOptional.orElseThrow(() -> new RuntimeException("stage bedrijf not found"));

        stageBedrijf.setAdress(adress);
        return stageRepository.save(stageBedrijf);
    }

    public StageBedrijf createContactPersoon(String name, String email, Long stageBedrijfId) {

        ContactPersoon contactPersoon = new ContactPersoon();

        contactPersoon.setData(name, email);

        Optional<StageBedrijf> stageBedrijfOptional = getStageBedrijfById(stageBedrijfId);
        StageBedrijf stageBedrijf = stageBedrijfOptional.orElseThrow(() -> new RuntimeException("stage bedrijf not found"));

        stageBedrijf.setContactPersoon(contactPersoon);
        return stageRepository.save(stageBedrijf);
    }

    public StageBedrijf createStage(Long stageBedrijfId, String name, String vacancyType, Date startInternship,
                                    Date finishInternship, String trainingStructure, String course, String HU_semester,
                                    String ICT_major, String academic_year, List<String> work_days) {

        Optional<StageBedrijf> stageBedrijfOptional = getStageBedrijfById(stageBedrijfId);
        StageBedrijf stageBedrijf = stageBedrijfOptional.orElseThrow(() -> new RuntimeException("stage bedrijf not found"));

        Stage stage = new Stage(name, stageBedrijf, vacancyType, startInternship, finishInternship, trainingStructure,
                course, HU_semester, ICT_major, academic_year, work_days);

        stageBedrijf.addStage(stage);

        return stageRepository.save(stageBedrijf);
    }

    public Optional<StageBedrijf> getStageBedrijfById(Long id) {
        return stageRepository.findById(id);
    }

    public List<StageBedrijf> getAllStageBedrijf() {
        return stageRepository.findAll();
    }
}
