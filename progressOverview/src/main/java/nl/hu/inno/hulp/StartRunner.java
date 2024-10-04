package nl.hu.inno.hulp;

import nl.hu.inno.hulp.progressOverview.data.dto.ActivityDTO;
import nl.hu.inno.hulp.progressOverview.data.dto.InternshipResponse;
import nl.hu.inno.hulp.progressOverview.domain.Internship;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

//@Component
//public class StartRunner implements CommandLineRunner {
//    private final RestTemplate restTemplate = new RestTemplate();
//
//    @Override
//    public void run(String... args) throws Exception {
//        ResponseEntity<InternshipResponse[]> response = this.restTemplate.getForEntity("http://localhost:8080/vacancy/internship", InternshipResponse[].class);
//        List<Internship> internships = Arrays.stream(response.getBody())
//                .map(
//                        internshipResponse -> new Internship(internshipResponse.getId(), internshipResponse.getStudentId())
//                ).toList();
//
//    }
//}
