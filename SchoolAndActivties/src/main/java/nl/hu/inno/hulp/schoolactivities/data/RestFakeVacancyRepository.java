package nl.hu.inno.hulp.schoolactivities.data;

import nl.hu.inno.hulp.schoolactivities.domain.fakeEntities.FakeVacancy;
import org.springframework.context.annotation.Primary;
import org.springframework.http.*;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.net.URI;

import java.net.URI;
import java.util.*;

@Primary
@Component
public class RestFakeVacancyRepository implements ReadOnlyVacancyRepository{

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public List<FakeVacancy> getFilteredVacancies()
    {
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("id", null);
        requestBody.put("name", null);
        requestBody.put("internshipCompanyName", null);
        requestBody.put("internshipTaskName", null);
        requestBody.put("vacancyType", null);
        requestBody.put("startInternship", null);
        requestBody.put("finishInternship", null);
        requestBody.put("trainingStructure", null);
        requestBody.put("course", null);
        requestBody.put("HU_semester", null);
        requestBody.put("ICT_major", null);
        requestBody.put("academic_year", null);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);

        ResponseEntity<FakeVacancy[]> response = restTemplate.postForEntity(
                "http://localhost:8080/vacancy/filtered",
                request,
                FakeVacancy[].class);

        return List.of(response.getBody());
    }
}
