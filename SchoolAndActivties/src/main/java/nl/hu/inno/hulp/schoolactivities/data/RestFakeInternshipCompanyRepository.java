package nl.hu.inno.hulp.schoolactivities.data;

import nl.hu.inno.hulp.schoolactivities.domain.fakeEntities.FakeInternship;
import nl.hu.inno.hulp.schoolactivities.domain.fakeEntities.FakeInternshipCompany;
import org.springframework.context.annotation.Primary;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Primary
@Component
public class RestFakeInternshipCompanyRepository implements ReadOnlyCompanyRepository{

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public List<FakeInternshipCompany> getAllCompanies() {
        ResponseEntity<FakeInternshipCompany[]> response = restTemplate.getForEntity("http://localhost:8080/vacancy/company", FakeInternshipCompany[].class);
        return List.of(response.getBody());
    }
}
