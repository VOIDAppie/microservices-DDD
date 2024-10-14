package nl.hu.inno.hulp.schoolactivities.presentation;

import jakarta.validation.Valid;
import nl.hu.inno.hulp.schoolactivities.application.ActivityService;
import nl.hu.inno.hulp.schoolactivities.application.DTO.ActivityDTO;
import nl.hu.inno.hulp.schoolactivities.application.DTO.response.ActivityResponse;
import nl.hu.inno.hulp.schoolactivities.rabbitmq.RabbitMQConsumer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@Validated
@RestController
@RequestMapping("/activity")
public class ActivityController {

    private final ActivityService activityService;

    private final RabbitMQConsumer rabbitMQConsumer;

    public ActivityController(ActivityService activityService, RabbitMQConsumer rabbitMQConsumer) {
        this.activityService = activityService;
        this.rabbitMQConsumer = rabbitMQConsumer;
    }

    @PostMapping
    public ActivityResponse createActivity(@Valid @RequestBody ActivityDTO dto) {
        try {
            System.out.println(dto.activity() + " - " + dto.studentId());
            return this.activityService.createActivity(dto.studentId(), dto.activity());
        } catch (Exception exception) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    exception.getMessage()
            );
        }
    }
}
