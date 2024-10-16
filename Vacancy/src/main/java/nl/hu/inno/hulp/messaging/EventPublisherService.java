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

    //vacancy
    @Value("${rabbitmq.vacancy.exchange.name}")
    private String vacancyExchange;
    @Value("${rabbitmq.vacancy.routing.key}")
    private String vacancyRoutingKey;

    //internship
    @Value("${rabbitmq.internship.exchange.name}")
    private String internshipExchange;
    @Value("${rabbitmq.internship.routing.key}")
    private String internshipRoutingKey;


    //company
    @Value("${rabbitmq.internshipcompany.exchange.name}")
    private String internshipcompanyExchange;
    @Value("${rabbitmq.internshipcompany.routing.key}")
    private String internshipcompanyRoutingKey;

    public EventPublisherService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendVacancyEvent(Event event, VacancyResponse vacancyResponse) {
        VacancyEventDTO vacancyEvent = new VacancyEventDTO(event, vacancyResponse);
        rabbitTemplate.convertAndSend(vacancyExchange, vacancyRoutingKey, vacancyEvent);
    }

    public void sendInternshipEvent(Event event, InternshipResponse internshipResponse) {
        InternshipEventDTO internshipEvent = new InternshipEventDTO(event, internshipResponse);
        rabbitTemplate.convertAndSend(internshipExchange, internshipRoutingKey, internshipEvent);
    }

    public void sendInternshipCompanyEvent(Event event, InternshipCompanyResponse companyResponse) {
        InternshipCompanyEventDTO companyEvent = new InternshipCompanyEventDTO(event, companyResponse);
        rabbitTemplate.convertAndSend(internshipcompanyExchange, internshipcompanyRoutingKey, companyEvent);
    }
}