package nl.hu.inno.hulp.schoolactivities.application.listeners;

import nl.hu.inno.hulp.schoolactivities.application.VacancyInternshipAndInternshipCompanyService;
import nl.hu.inno.hulp.schoolactivities.application.listeners.events.InternshipEvent;
import nl.hu.inno.hulp.schoolactivities.application.listeners.events.VacancyEvent;
import nl.hu.inno.hulp.schoolactivities.domain.Vacancy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class VacancyEventListener {

    private static final Logger logger = LoggerFactory.getLogger(VacancyEventListener.class);
    private final VacancyInternshipAndInternshipCompanyService vacancyInternshipAndInternshipCompanyService;

    public VacancyEventListener(VacancyInternshipAndInternshipCompanyService vacancyInternshipAndInternshipCompanyService) {
        this.vacancyInternshipAndInternshipCompanyService = vacancyInternshipAndInternshipCompanyService;
    }

    @RabbitListener(queues = "${rabbitmq.vacancy.queue.name}")
    public void handleEvent(VacancyEvent vacancyEvent)
    {
        logger.info("Received vacancy event: {}", vacancyEvent.e());
        vacancyInternshipAndInternshipCompanyService.processVacancyEvent(vacancyEvent);
    }

}
