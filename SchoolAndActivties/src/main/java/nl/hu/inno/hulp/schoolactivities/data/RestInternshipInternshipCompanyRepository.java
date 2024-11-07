package nl.hu.inno.hulp.schoolactivities.data;

import nl.hu.inno.hulp.schoolactivities.data.DTO.InternshipCompanyResponse;
import nl.hu.inno.hulp.schoolactivities.data.interfaces.InternshipCompanyRepository;
import nl.hu.inno.hulp.schoolactivities.domain.InternshipCompany;
import org.springframework.context.annotation.Primary;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class RestInternshipInternshipCompanyRepository implements InternshipCompanyRepository {

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public List<InternshipCompany> getAllInternshipCompanies()
    {
        try {
            ResponseEntity<InternshipCompanyResponse[]> response = restTemplate.getForEntity("http://localhost:8080/vacancy/company", InternshipCompanyResponse[].class);
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                return Arrays.stream(response.getBody())
                        .map(i -> new InternshipCompany(i.getId(), i.getName(), i.getVacancieIds()))
                        .collect(Collectors.toList());
            }
        } catch (RestClientException e) {
            System.out.println("Fout bij het ophalen van de stages: " + e.getMessage());
        }
        return new ArrayList<>();
    }

    @Override
    public List<InternshipCompany> getCompaniesForVacancies(List<Long> vacancyIds) {
            return this.getAllInternshipCompanies().stream()
                    .filter(company -> company.getVacancieIds().stream().anyMatch(vacancyIds::contains))
                    .map(i -> new InternshipCompany(i.getId(), i.getName(), i.getVacancieIds()))
                    .collect(Collectors.toList());
    }
}
