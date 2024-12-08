package nl.hu.inno.hulp.data.couchDBconfig;

import com.cloudant.client.api.ClientBuilder;
import com.cloudant.client.api.CloudantClient;
import nl.hu.inno.hulp.data.CompanyRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.net.MalformedURLException;
import java.net.URL;

@Configuration
public class CouchDBConfig {

    @Bean
    public CloudantClient cloudantClient() throws MalformedURLException {
        return ClientBuilder.url(new URL("http://localhost:5984"))
                .username("onstage")
                .password("onstage")
                .build();
    }

    @Bean
    public CompanyRepository companyRepository(CloudantClient cloudantClient) {
        return new CompanyRepository(cloudantClient);
    }
}
