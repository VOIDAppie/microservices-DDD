package nl.hu.inno.hulp.schoolactivities.application.listeners;

import nl.hu.inno.hulp.schoolactivities.application.DetailledInternshipsOfSchoolService;
import nl.hu.inno.hulp.schoolactivities.application.listeners.events.InternshipCompanyEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class InternshipCompanyEventListener {

    private static final Logger logger = LoggerFactory.getLogger(InternshipCompanyEventListener.class);
    private final DetailledInternshipsOfSchoolService detailledInternshipsOfSchoolService;

    public InternshipCompanyEventListener(DetailledInternshipsOfSchoolService detailledInternshipsOfSchoolService) {
        this.detailledInternshipsOfSchoolService = detailledInternshipsOfSchoolService;
    }

    @RabbitListener(queues = "${rabbitmq.internshipcompany.queue.name}")
    public void handleEvent(InternshipCompanyEvent internshipCompanyEvent) {
        logger.info("Received internship-company event: {}", internshipCompanyEvent.e());
        detailledInternshipsOfSchoolService.processInternshipCompanyEvent(internshipCompanyEvent);
    }
}
