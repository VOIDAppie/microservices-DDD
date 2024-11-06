package nl.hu.inno.hulp.schoolactivities.application.listeners;

import nl.hu.inno.hulp.schoolactivities.application.DetailledInternshipsOfSchoolService;
import nl.hu.inno.hulp.schoolactivities.application.listeners.events.InternshipEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class InternshipEventListener {

    private static final Logger logger = LoggerFactory.getLogger(InternshipEventListener.class);
    private final DetailledInternshipsOfSchoolService detailledInternshipsOfSchoolService;

    public InternshipEventListener(DetailledInternshipsOfSchoolService detailledInternshipsOfSchoolService) {
        this.detailledInternshipsOfSchoolService = detailledInternshipsOfSchoolService;
    }

    @RabbitListener(queues = "${rabbitmq.internship.queue.name}")
    public void handleEvent(InternshipEvent internshipEvent)
    {
        logger.info("Received internship event: {}", internshipEvent.e());
        detailledInternshipsOfSchoolService.processInternshipEvent(internshipEvent);
    }
}
