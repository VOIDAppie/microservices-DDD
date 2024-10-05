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
        ResponseEntity<FakeVacancy[]> response = restTemplate.getForEntity("http://localhost:8080/vacancy/filtered", FakeVacancy[].class);
        return List.of(response.getBody());
    }
}
