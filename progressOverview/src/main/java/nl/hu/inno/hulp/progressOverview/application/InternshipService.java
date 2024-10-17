package nl.hu.inno.hulp.progressOverview.application;

import nl.hu.inno.hulp.progressOverview.application.dto.NewInternship;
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

        } else {
            List<Internship> internships = internshipExternalService.getAllInternships();

            return internships.stream()
                    .filter(
                            internship -> internship.getInternshipId().equals(internshipId)
                    ).findFirst();
        }
    }

    public void register(NewInternship newInternship) {
        if (!this.internShipRepository.existsById(newInternship.internshipId())){
            //This check is to ensure that registering a new internship
            // with no logs can't overwrite a preexisting internship with logs

            //This does not check the external service,
            // because if this method gets called while processing a rabbitMQ message and the external service is down.
            //Then there will be a loop until the service is back online
            internShipRepository.save(
                    new Internship(
                            newInternship.internshipId(),
                            newInternship.studentId()
                    )
            );
        }
    }
}
