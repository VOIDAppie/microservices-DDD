package nl.hu.inno.hulp.progressOverview.data;

import nl.hu.inno.hulp.progressOverview.domain.Internship;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@Repository
public class InternshipRepositoryCouchdb {
    private final RestTemplate restTemplate = new RestTemplate();
    @Value("${progressOverview.couchdb.ip}")
    private String ip;
    @Value("${progressOverview.couchdb.port}")
    private String port;
    @Value("${progressOverview.couchdb.COUCHDB_USER}")
    private String user;
    @Value("${progressOverview.couchdb.COUCHDB_PASSWORD}")
    private String password;
    @Value("${progressOverview.couchdb.dbName.internship}")
    private String internshipDBName;

    public Internship save(Internship internship){
        HttpEntity<Internship> internshipHttpEntity = new HttpEntity<>(internship);
        ResponseEntity<Internship> response = this.restTemplate.postForEntity(
                "http://"+user+password+"@"+ ip +":"+port+"/"+internshipDBName,
                internshipHttpEntity,
                Internship.class
        );

        return response.getBody();
    }
    public Optional<Internship> findById(String id){
        ResponseEntity<Internship> response = this.restTemplate.getForEntity(
                "http://"+user+password+"@"+ ip +":"+port+"/"+internshipDBName+"/"+id,
                Internship.class
        );

        return Optional.ofNullable(response.getBody());
    }

}
