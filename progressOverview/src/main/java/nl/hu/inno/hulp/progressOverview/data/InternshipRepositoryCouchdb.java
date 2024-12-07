package nl.hu.inno.hulp.progressOverview.data;

import nl.hu.inno.hulp.progressOverview.domain.Internship;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@Repository
public class InternshipRepositoryCouchdb {
    private final RestTemplate restTemplate = new RestTemplate();
    @Value("${progressOverview.couchdb.url}")
    private String url;
    @Value("${progressOverview.couchdb.dbName.internship}")
    private String internshipDBName;

    @Value("${progressOverview.couchdb.COUCHDB_USER}")
    private String user;
    @Value("${progressOverview.couchdb.COUCHDB_PASSWORD}")
    private String password;

    public Internship save(Internship internship){

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setBasicAuth(user, password);
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);

        try {
            ResponseEntity<Internship> responseEntity = restTemplate.exchange(
                    url+"/"+internshipDBName+"/"+internship.getInternshipId(),
                    HttpMethod.PUT,
                    new HttpEntity<>(internship, httpHeaders),
                    Internship.class
            );


            return responseEntity.getBody();
        } catch (HttpClientErrorException e) {
            throw new RuntimeException(e);
        }
    }
    public Optional<Internship> findById(String id){
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setBasicAuth(user, password);

        try {
            ResponseEntity<Internship> responseEntity =restTemplate.exchange(
                    url+"/"+internshipDBName+"/"+id,
                    HttpMethod.GET,
                    new HttpEntity<>(httpHeaders),
                    Internship.class
            );

            return Optional.ofNullable(responseEntity.getBody());
        } catch (RestClientException e) {
            return Optional.empty();
        }

//        ResponseEntity<Internship> response = this.restTemplate.getForEntity(
//                url+internshipDBName+"/"+id,
//                Internship.class
//        );
//
//        return Optional.ofNullable(response.getBody());
    }
    public boolean existsById(String id){
        Optional<Internship> internship = findById(id);

        return internship.isPresent();
    }

}
