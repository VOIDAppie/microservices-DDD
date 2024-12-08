package nl.hu.inno.hulp.progressOverview.application;

import nl.hu.inno.hulp.progressOverview.application.dto.NewInternship;
import nl.hu.inno.hulp.progressOverview.data.InternShipRepository;
import nl.hu.inno.hulp.progressOverview.data.InternshipExternalService;
import nl.hu.inno.hulp.progressOverview.data.InternshipRepositoryCouchdb;
import nl.hu.inno.hulp.progressOverview.domain.Internship;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class InternshipService {
    private InternshipRepositoryCouchdb internShipRepository;
    private InternshipExternalService internshipExternalService;

    public InternshipService(InternshipRepositoryCouchdb internShipRepository, InternshipExternalService internshipExternalService) {
        this.internShipRepository = internShipRepository;
        this.internshipExternalService = internshipExternalService;
    }

    public Internship save(Internship internship){
        /* TODO : ask about consistency problems
        * Ik wil dat je niet een lege internship kan opslaan over een al bestaande internship met logs.
        * Ik kan niet zomaar de internship nemen met de meeste logs want,
        * dan later niet functionaliteit toevoegen om een log te verwijderen
        * */
        return this.internShipRepository.save(internship);
    }


    public Optional<Internship> getInternshipById(String internshipId) {
        Optional<Internship> optionalInternship = this.internShipRepository.findById(internshipId);

        if (optionalInternship.isPresent()){
            return optionalInternship;

        } else {
            Optional<Internship> internshipOptional = internshipExternalService.getInternshipById(internshipId);

            if (internshipOptional.isPresent()){
                Internship internship = internshipOptional.get();

                internshipExternalService.getInternshipById(internshipId);

                this.register(new NewInternship(internship.getInternshipId(), internship.getInternId()));

                return getInternshipById(internshipId);

            } else {
                return Optional.empty();
            }
        }
    }

    public void register(NewInternship newInternship) {
        if (!this.internShipRepository.existsById(newInternship.internshipId())){
            //This check is to ensure that registering a new internship
            // with no logs can't overwrite a preexisting internship with logs

            //This does not check the external service,
            // because if this method gets called while processing a rabbitMQ message and the external service is down.
            //Then there will be a loop until the service is back online
            internShipRepository.register(
                    newInternship
            );
        }
    }
}
