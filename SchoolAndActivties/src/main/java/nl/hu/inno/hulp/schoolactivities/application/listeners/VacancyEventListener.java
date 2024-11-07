package nl.hu.inno.hulp.schoolactivities.application.listeners;

import nl.hu.inno.hulp.schoolactivities.application.DetailledInternshipsOfSchoolService;
import nl.hu.inno.hulp.schoolactivities.application.listeners.events.VacancyEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class VacancyEventListener {

    private static final Logger logger = LoggerFactory.getLogger(VacancyEventListener.class);
    private final DetailledInternshipsOfSchoolService detailledInternshipsOfSchoolService;

    public VacancyEventListener(DetailledInternshipsOfSchoolService detailledInternshipsOfSchoolService) {
        this.detailledInternshipsOfSchoolService = detailledInternshipsOfSchoolService;
    }

    @RabbitListener(queues = "${rabbitmq.vacancy.queue.name}")
    public void handleEvent(VacancyEvent vacancyEvent)
    {
        logger.info("Received vacancy event: {}", vacancyEvent.e());
        detailledInternshipsOfSchoolService.processVacancyEvent(vacancyEvent);
    }

}
