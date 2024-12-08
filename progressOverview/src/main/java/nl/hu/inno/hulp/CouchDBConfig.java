package nl.hu.inno.hulp;

import jakarta.annotation.PostConstruct;
import nl.hu.inno.hulp.progressOverview.domain.Internship;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Configuration
public class CouchDBConfig {
    @Value("${progressOverview.couchdb.url}")
    private String url;
    @Value("${progressOverview.couchdb.dbName.internship}")
    private String internshipDBName;

    @Value("${progressOverview.couchdb.COUCHDB_USER}")
    private String user;
    @Value("${progressOverview.couchdb.COUCHDB_PASSWORD}")
    private String password;

    private final RestTemplate restTemplate = new RestTemplate();

    @PostConstruct
    public void makeDatabaseInstance(){
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setBasicAuth(user, password);
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);

        System.out.println(url);
        System.out.println(url + internshipDBName);

        try {
            ResponseEntity<Internship> responseEntity = restTemplate.exchange(
                    url+"/"+internshipDBName,
                    HttpMethod.PUT,
                    new HttpEntity<>(httpHeaders),
                    Internship.class
            );

        } catch (HttpClientErrorException e) {
            switch (e.getStatusCode().value()){
                case 412 -> System.out.println(e.getMessage());
                default -> throw  new RuntimeException(e);
            }
        }

        System.out.println("I am going to start foaming from the mouth");
    }
}
