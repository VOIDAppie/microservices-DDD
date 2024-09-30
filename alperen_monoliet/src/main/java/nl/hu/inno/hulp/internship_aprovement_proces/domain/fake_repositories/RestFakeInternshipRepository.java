//package nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_repositories;
//
//import nl.hu.inno.hulp.internship_aprovement_proces.data.fake_repositories.ReadOnlyInternshipServiceRepository;
//import nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities.FakeInternship;
//import org.springframework.context.annotation.Primary;
//import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Component;
//import org.springframework.web.client.RestTemplate;
//
//import java.util.Optional;
//
//@Primary
//@Component
//public class RestFakeInternshipRepository implements ReadOnlyInternshipServiceRepository {
//
//    private final RestTemplate restTemplate = new RestTemplate();
//    @Override
//    public Optional<FakeInternship> getInternshipById(Long internshipId) {
//        ResponseEntity<FakeInternship> response = this.restTemplate.getForEntity("http://localhost:8080/vacancy/internship", F)
//    }
//}
