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
    /* TODO: ask about entering item in personal queue
    * - Probleem
    * Ik wil een event sturen als er in de external internship service een internship gezocht wordt,
    *   omdat ik will dat mijn applicatie dan zijn locale data base update.
    *
    *
    * - Overwogen oplossingen
    *   - oplossing 1: self messaging
    *      Ik dacht eraan om dit te doen via een 'internship-list-out-of-date' event te sturen,
    *       en ook meteen een listener te hebben op de zelfde queue.
    *   - oplossing 2: doe het meteen
    *       Ik ook meteen als het blijkt dat er een internship mist alle internships opvragen,
    *        en meteen ook alle missende internship in de locale database te zetten.
    *       Ik ben alleen bang dat dit mogelijk teveel kost als je de applicatie meer gebruikers en data heeft.
    * */
}

