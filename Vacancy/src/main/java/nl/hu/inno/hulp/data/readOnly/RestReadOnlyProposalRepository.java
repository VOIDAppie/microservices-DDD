package nl.hu.inno.hulp.data.readOnly;

import nl.hu.inno.hulp.data.readOnly.DTO.ProposalDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Component
public class RestReadOnlyProposalRepository implements nl.hu.inno.hulp.data.readOnly.interfaces.ReadOnlyProposalRepository {
    private RestTemplate restTemplate = new RestTemplate();

    @Override
    public List<ProposalDTO> findAll() {
        try {
            ResponseEntity<ProposalDTO[]> proposalResponse = restTemplate.getForEntity("http://localhost:8083/proposals/alllogs", ProposalDTO[].class);
            return List.of(Objects.requireNonNull(proposalResponse.getBody()));
        } catch (RestClientException restClientException) {
            System.out.println("exception: " + restClientException.getMessage());
            return new ArrayList<>();
        }
    }
}
