package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.application;

import jakarta.transaction.Transactional;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.data.InternshipRepository;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class InternshipService {
    private InternshipRepository internshipRepository;

    public InternshipService(InternshipRepository internshipRepository) {
        this.internshipRepository = internshipRepository;
    }

    public InternshipCompany createStageBedrijf(String name) {
        InternshipCompany internshipCompany = new InternshipCompany();
        internshipCompany.createBedrijf(name);
        return internshipRepository.save(internshipCompany);
    }

    public InternshipCompany createAdress(String streetName, int streetNumber,
                                          String city, String country, String postcode, Long stageBedrijfId) {

        Adress adress = new Adress(streetName, streetNumber, city, country, postcode);

        Optional<InternshipCompany> stageBedrijfOptional = getStageBedrijfById(stageBedrijfId);
        InternshipCompany internshipCompany = stageBedrijfOptional.orElseThrow(() -> new RuntimeException("stage bedrijf not found"));

        internshipCompany.setAdress(adress);
        return internshipRepository.save(internshipCompany);
    }

    public InternshipCompany createContactPersoon(String name, String email, Long stageBedrijfId) {

        ContactPersoon contactPersoon = new ContactPersoon();

        contactPersoon.setData(name, email);

        Optional<InternshipCompany> stageBedrijfOptional = getStageBedrijfById(stageBedrijfId);
        InternshipCompany internshipCompany = stageBedrijfOptional.orElseThrow(() -> new RuntimeException("stage bedrijf not found"));

        internshipCompany.setContactPersoon(contactPersoon);
        return internshipRepository.save(internshipCompany);
    }

    public InternshipCompany createStage(Long stageBedrijfId, String name, String vacancyType, Date startInternship,
                                         Date finishInternship, String trainingStructure, String course, String HU_semester,
                                         String ICT_major, String academic_year, List<String> work_days) {

        Optional<InternshipCompany> stageBedrijfOptional = getStageBedrijfById(stageBedrijfId);
        InternshipCompany stageBedrijf = stageBedrijfOptional.orElseThrow(() -> new RuntimeException("stage bedrijf not found"));

        Stage stage = new Stage(name, vacancyType, startInternship, finishInternship, trainingStructure,
                course, HU_semester, ICT_major, academic_year, work_days);

        stageBedrijf.addStage(stage);

        return internshipRepository.save(stageBedrijf);
    }

    public List<Stage> getFileterdInternships() {
        List<InternshipCompany> allCompanies = getAllStageBedrijf();
        List<Stage> allInternships = new ArrayList<>();

        for (InternshipCompany internshipCompany : allCompanies) {
            allInternships.addAll(internshipCompany.getStages());
        }

        return allInternships;
    }

    public Optional<InternshipCompany> getStageBedrijfById(Long id) {
        return internshipRepository.findById(id);
    }

    public List<InternshipCompany> getAllStageBedrijf() {
        return internshipRepository.findAll();
    }
}
