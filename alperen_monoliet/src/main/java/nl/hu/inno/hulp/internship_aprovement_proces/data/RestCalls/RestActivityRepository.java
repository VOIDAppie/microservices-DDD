package nl.hu.inno.hulp.internship_aprovement_proces.data.RestCalls;

import nl.hu.inno.hulp.internship_aprovement_proces.application.ProposalService;
import nl.hu.inno.hulp.internship_aprovement_proces.data.fake_repositories.ReadOnlyActivityServiceRepository;
import nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities.FakeActivityResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
public class RestActivityRepository implements ReadOnlyActivityServiceRepository {
    private final RestTemplate restTemplate = new RestTemplate();
    Logger logger = LoggerFactory.getLogger(ProposalService.class);


    @Override
    public Optional<FakeActivityResponse> createActivity(Long studentId, String action) {
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("studentId", studentId);
        requestBody.put("activity", action);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> requestEntity = new HttpEntity<>(requestBody, headers);

        logger.debug(Objects.requireNonNull(requestEntity.getBody()).get("studentId") + " - " + requestEntity.getBody().get("action"));

        ResponseEntity<FakeActivityResponse> response = this.restTemplate.postForEntity("http://localhost:8081/activity", requestEntity,FakeActivityResponse.class);
        if (response.getStatusCode().is2xxSuccessful()) {
            return Optional.of(response.getBody());
        } else {
            return Optional.empty();
        }
    }
}
