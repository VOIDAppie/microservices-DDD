package nl.hu.inno.hulp.schoolactivities.application.listeners;

import nl.hu.inno.hulp.schoolactivities.application.VacancyInternshipAndInternshipCompanyService;
import nl.hu.inno.hulp.schoolactivities.application.listeners.events.InternshipCompanyEvent;
import nl.hu.inno.hulp.schoolactivities.domain.InternshipCompany;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class InternshipCompanyEventListener {

    private static final Logger logger = LoggerFactory.getLogger(InternshipCompanyEventListener.class);
    private final VacancyInternshipAndInternshipCompanyService vacancyInternshipAndInternshipCompanyService;

    public InternshipCompanyEventListener(VacancyInternshipAndInternshipCompanyService vacancyInternshipAndInternshipCompanyService) {
        this.vacancyInternshipAndInternshipCompanyService = vacancyInternshipAndInternshipCompanyService;
    }

    @RabbitListener(queues = "${rabbitmq.internshipcompany.queue.name}")
    public void handleEvent(InternshipCompanyEvent internshipCompanyEvent) {
        logger.info("Received internship-company event: {}", internshipCompanyEvent.e());
        vacancyInternshipAndInternshipCompanyService.processInternshipCompanyEvent(internshipCompanyEvent);
    }
}
