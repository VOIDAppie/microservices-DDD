package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.application;

import jakarta.transaction.Transactional;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.application.DTO.InternshipFilterRequest;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.data.InternshipRepository;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class InternshipService {
    private static InternshipRepository internshipRepository;

    public InternshipService(InternshipRepository internshipRepository) {
        this.internshipRepository = internshipRepository;
    }

    public InternshipCompany createCompany(String name, String streetName, int streetNumber,
                            String country, String city, String postcode) {
        Adress adress = new Adress(streetName, streetNumber, country, city  , postcode);
        InternshipCompany internshipCompany = new InternshipCompany(name, adress);
        return internshipRepository.save(internshipCompany);
    }

    public List<Vacancy> getFileterdInternships(InternshipFilterRequest internshipFilterRequest) {
        List<InternshipCompany> allCompanies = getAllStageBedrijf();
        List<Vacancy> allInternships = new ArrayList<>();

        for (InternshipCompany internshipCompany : allCompanies) {
            allInternships.addAll(internshipCompany.getStages());
        }

        return allInternships.stream()
                .filter(stage ->
                                (internshipFilterRequest.getName() == null || stage.getName().contains(internshipFilterRequest.getName())) &&
                                (internshipFilterRequest.getInternshipTaskName() == null || stage.getInternshipTask().getNaam().contains(internshipFilterRequest.getInternshipTaskName())) &&
                                (internshipFilterRequest.getInternshipCompanyName() == null || stage.getInternshipCompany().contains(internshipFilterRequest.getInternshipCompanyName())) &&
                                (internshipFilterRequest.getVacancyType() == null || stage.getVacancyType().equals(internshipFilterRequest.getVacancyType())) &&
                                (internshipFilterRequest.getStartInternship() == null || !stage.getStartInternship().before(internshipFilterRequest.getStartInternship())) &&
                                (internshipFilterRequest.getFinishInternship() == null || !stage.getFinishInternship().after(internshipFilterRequest.getFinishInternship())) &&
                                (internshipFilterRequest.getTrainingStructure() == null || stage.getTrainingStructure().equals(internshipFilterRequest.getTrainingStructure())) &&
                                (internshipFilterRequest.getCourse() == null || stage.getCourse().equals(internshipFilterRequest.getCourse())) &&
                                (internshipFilterRequest.getHU_semester() == null || stage.getHU_semester().equals(internshipFilterRequest.getHU_semester())) &&
                                (internshipFilterRequest.getICT_major() == null || stage.getICT_major().equals(internshipFilterRequest.getICT_major())) &&
                                (internshipFilterRequest.getAcademic_year() == null || stage.getAcademic_year().equals(internshipFilterRequest.getAcademic_year()))
                )
                .collect(Collectors.toList());
    }
//checken of Internship bestaat, op internet gezocht hoe streams werken.
    public Optional<Vacancy> getInternshipById(Long internshipId) {
        List<InternshipCompany> allCompanies = getAllStageBedrijf();
        for (InternshipCompany company : allCompanies) {
            Optional<Vacancy> internship = company.getStages().stream()
                    .filter(stage -> stage.getId().equals(internshipId))
                    .findFirst();
            if (internship.isPresent()) {
                return internship;
            }
        }
        return Optional.empty();
    }


    public Optional<InternshipCompany> getStageBedrijfById(Long id) {
        return internshipRepository.findById(id);
    }

    public static List<InternshipCompany> getAllStageBedrijf() {
        return internshipRepository.findAll();
    }
}
