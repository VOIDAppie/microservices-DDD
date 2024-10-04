package nl.hu.inno.hulp.progressOverview.application;

import nl.hu.inno.hulp.progressOverview.data.InternShipRepository;
import nl.hu.inno.hulp.progressOverview.data.InternshipExternalService;
import nl.hu.inno.hulp.progressOverview.domain.Internship;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class InternshipService {
    private InternShipRepository internShipRepository;
    private InternshipExternalService internshipExternalService;

    public InternshipService(InternShipRepository internShipRepository, InternshipExternalService internshipExternalService) {
        this.internShipRepository = internShipRepository;
        this.internshipExternalService = internshipExternalService;
    }

    public Internship save(Internship internship){
        return this.internShipRepository.save(internship);
    }

    public Optional<Internship> getInternshipById(Long internshipId) {
        Optional<Internship> optionalInternship = this.internShipRepository.findAll()
                .stream()
                .filter(
                        internship -> internship.getInternshipId().equals(internshipId)
                ).findFirst();
        if (optionalInternship.isPresent()){
            return optionalInternship;

        } else if (doesInternshipExistExternal(internshipId)){
            List<Internship> internships = internshipExternalService.getAllInternships();

            return internships.stream()
                    .filter(
                            internship -> internship.getInternshipId().equals(internshipId)
                    ).findFirst();
        } else {
            return Optional.empty();
        }
    }

    private boolean doesInternshipExistExternal(Long internshipId){
        Optional<Internship> optionalInternship = this.internshipExternalService
                .getAllInternships()
                .stream()
                .filter(
                        internship -> internship.getInternshipId().equals(internshipId)
                ).findFirst();
        return optionalInternship.isPresent();
    }
}
