package nl.hu.inno.hulp.data.readOnly;

import nl.hu.inno.hulp.data.readOnly.DTO.ProposalDTO;
import nl.hu.inno.hulp.data.readOnly.interfaces.ReadOnlyProposalRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Objects;

@Component
public class JpaReadOnlyProposalRepository implements ReadOnlyProposalRepository {
    private RestTemplate restTemplate = new RestTemplate();

    @Override
    public List<ProposalDTO> findAll() {
        ResponseEntity<ProposalDTO[]> proposalResponse = restTemplate.getForEntity("http://localhost:8083/proposals/alllogs", ProposalDTO[].class);
        return List.of(Objects.requireNonNull(proposalResponse.getBody()));
    }
}
