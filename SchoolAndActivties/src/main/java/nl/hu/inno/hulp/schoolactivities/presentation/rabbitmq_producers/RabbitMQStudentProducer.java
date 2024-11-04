package nl.hu.inno.hulp.schoolactivities.presentation.rabbitmq_producers;

import nl.hu.inno.hulp.schoolactivities.presentation.dto.StudentEventDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class RabbitMQStudentProducer {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.student.exchange.name}")
    private String studentExchange;

    @Value("${rabbitmq.student.routing.key}")
    private String studentKey;

    public void createdStudent(StudentEventDTO studentEventDTO)
    {
        rabbitTemplate.convertAndSend(studentExchange, studentKey, studentEventDTO);
    }

}
