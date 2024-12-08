package nl.hu.inno.hulp.internship_aprovement_proces.data.restcalls;

import nl.hu.inno.hulp.internship_aprovement_proces.application.ProposalService;
import nl.hu.inno.hulp.internship_aprovement_proces.data.external_repositories.ActivityServiceRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.application.response.ActivityResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

@Primary
@Component
public class RestActivityRepository implements ActivityServiceRepository {
    private final RestTemplate restTemplate = new RestTemplate();
    Logger logger = LoggerFactory.getLogger(ProposalService.class);

    @Value("${activity.service.base-url}")
    private String baseUrl;

    @Override
    public Optional<ActivityResponse> createActivity(String  studentId, String action) {
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("studentId", studentId);
        requestBody.put("activity", action);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> requestEntity = new HttpEntity<>(requestBody, headers);

        logger.debug(Objects.requireNonNull(requestEntity.getBody()).get("studentId") + " - " + requestEntity.getBody().get("action"));

        String url = baseUrl + "/activity";
        ResponseEntity<ActivityResponse> response = this.restTemplate.postForEntity(url, requestEntity, ActivityResponse.class);
        if (response.getStatusCode().is2xxSuccessful()) {
            return Optional.of(response.getBody());
        } else {
            return Optional.empty();
        }
    }
}
