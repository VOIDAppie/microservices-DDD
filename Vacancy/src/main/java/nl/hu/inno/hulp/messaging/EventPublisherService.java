package nl.hu.inno.hulp.messaging;
import nl.hu.inno.hulp.application.DTO.responses.InternshipCompanyResponse;
import nl.hu.inno.hulp.application.DTO.responses.InternshipResponse;
import nl.hu.inno.hulp.application.DTO.responses.VacancyResponse;
import nl.hu.inno.hulp.messaging.recordDTO.InternshipCompanyEventDTO;
import nl.hu.inno.hulp.messaging.recordDTO.InternshipEventDTO;
import nl.hu.inno.hulp.messaging.recordDTO.VacancyEventDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class EventPublisherService {

    private final RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.vacancy.queue.name}")
    private String vacancyQueueName;

    @Value("${rabbitmq.internship.queue.name}")
    private String internshipQueueName;

    @Value("${rabbitmq.internshipcompany.queue.name}")
    private String internshipCompanyQueueName;

    public EventPublisherService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendVacancyEvent(Event event, VacancyResponse vacancyResponse) {
        VacancyEventDTO vacancyEvent = new VacancyEventDTO(event, vacancyResponse);
        rabbitTemplate.convertAndSend(vacancyQueueName, vacancyEvent);
    }

    public void sendInternshipEvent(Event event, InternshipResponse internshipResponse) {
        InternshipEventDTO internshipEvent = new InternshipEventDTO(event, internshipResponse);
        rabbitTemplate.convertAndSend(internshipQueueName, internshipEvent);
    }

    public void sendInternshipCompanyEvent(Event event, InternshipCompanyResponse companyResponse) {
        InternshipCompanyEventDTO companyEvent = new InternshipCompanyEventDTO(event, companyResponse);
        rabbitTemplate.convertAndSend(internshipCompanyQueueName, companyEvent);
    }
}