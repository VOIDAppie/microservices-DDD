package nl.hu.inno.hulp.progressOverview.presentation;

import nl.hu.inno.hulp.progressOverview.application.InternshipService;
import nl.hu.inno.hulp.progressOverview.application.dto.NewInternship;
import nl.hu.inno.hulp.progressOverview.presentation.dto.FullInternship;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class InternshipRabbitListener {
    private InternshipService internshipService;

    public InternshipRabbitListener(InternshipService internshipService) {
        this.internshipService = internshipService;
    }

    @RabbitListener(queues = "InternLogInternshipRegistrationQueue")
    public void registerInternship(FullInternship fullInternship){
        NewInternship newInternship = new NewInternship(fullInternship.id(), fullInternship.studentId());
        this.internshipService.register(newInternship);

    }
}
