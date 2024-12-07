package nl.hu.inno.hulp;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class CouchDBConfig {
    @Value("${progressOverview.couchdb.url}")
    private String url;
    @Value("${progressOverview.couchdb.dbName.internship}")
    private String internshipDBName;

    private final RestTemplate restTemplate = new RestTemplate();

//    @PostConstruct
//    public void makeDatabaseInstance(){
//        System.out.println(url);
//        System.out.println(url + internshipDBName);
//
//        this.restTemplate.setRequestFactory(new HttpComponentsClientHttpRequestFactory());
//        this.restTemplate.put(
//                url + internshipDBName,
//                null
//        );
//
//        System.out.println("I am going to start foaming from the mouth");
//    }
}
