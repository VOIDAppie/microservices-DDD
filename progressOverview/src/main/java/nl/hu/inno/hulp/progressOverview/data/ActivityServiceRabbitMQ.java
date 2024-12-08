package nl.hu.inno.hulp.progressOverview.data;

import nl.hu.inno.hulp.progressOverview.data.dto.ActivityDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class ActivityServiceRabbitMQ implements ActivityService {
    private RabbitTemplate rabbitTemplate;

    public ActivityServiceRabbitMQ(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public void shareLogActivity(String  studentId, String action) {
        rabbitTemplate.convertAndSend(
                "ActivityExchange",
                "ActivityKey",
                new ActivityDTO(studentId, action)
        );
    }
}
