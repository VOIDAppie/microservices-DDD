package nl.hu.inno.hulp.schoolactivities.presentation.rabbitmq_consumers;

import jakarta.persistence.EntityNotFoundException;
import nl.hu.inno.hulp.schoolactivities.application.ActivityService;
import nl.hu.inno.hulp.schoolactivities.application.DTO.ActivityRequest;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQActivityConsumer {

    private final ActivityService activityService;

    public RabbitMQActivityConsumer(ActivityService activityService) {
        this.activityService = activityService;
    }

// payload:
//    {
//        "studentId": 1,
//            "activity": "activity1"
//    }

    // Command
    @RabbitListener(queues = "ActivityQueue")
    public void createActivity(ActivityRequest activityRequest)
    {
        System.out.println("ActivityQueue aangeroepen");
        try {
            activityService.createActivity(activityRequest.studentId(), activityRequest.activity());
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
