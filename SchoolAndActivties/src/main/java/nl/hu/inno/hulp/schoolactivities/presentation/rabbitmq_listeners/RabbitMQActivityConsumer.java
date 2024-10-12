package nl.hu.inno.hulp.schoolactivities.presentation.rabbitmq_listeners;

import nl.hu.inno.hulp.schoolactivities.application.ActivityService;
import nl.hu.inno.hulp.schoolactivities.application.DTO.ActivityDTO;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQActivityConsumer {

    private final ActivityService activityService;

    public RabbitMQActivityConsumer(ActivityService activityService) {
        this.activityService = activityService;
    }

    @RabbitListener(queues = "ActivityQueue")
    public void handleMessage(ActivityDTO activityDTO)
    {
        try {
            System.out.println("ActivityQueue aangeroepen");
            activityService.createActivity(activityDTO.studentId(), activityDTO.activity());
        } catch (Exception e)
        {
            System.out.println("Error handling message: " + e.getMessage());
        }
    }
}
