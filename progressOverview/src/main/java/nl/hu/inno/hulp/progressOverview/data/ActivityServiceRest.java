package nl.hu.inno.hulp.progressOverview.data;

import nl.hu.inno.hulp.progressOverview.data.dto.ActivityDTO;
import nl.hu.inno.hulp.progressOverview.data.dto.ActivityResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

//@Primary
@Component
public class ActivityServiceRest implements ActivityService {
    private final RestTemplate restTemplate = new RestTemplate();
    @Value("${progressOverview.activity.service.host}")
    private String host;

    @Value("${progressOverview.activity.service.port}")
    private String port;

    @Override
    public void shareLogActivity(String  studentId, String action) {
        HttpEntity<ActivityDTO> activityDTOHttpEntity = new HttpEntity<>(new ActivityDTO(studentId, action));
        ResponseEntity<ActivityResponse> response = this.restTemplate.postForEntity(
                host+port+"/activity",
                activityDTOHttpEntity,
                ActivityResponse.class
        );
    }
}
