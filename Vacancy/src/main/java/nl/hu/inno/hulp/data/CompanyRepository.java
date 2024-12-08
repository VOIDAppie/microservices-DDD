package nl.hu.inno.hulp.data;


import com.cloudant.client.api.CloudantClient;
import com.cloudant.client.api.Database;
import nl.hu.inno.hulp.domain.InternshipCompany;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CompanyRepository {

    private final Database database;

    public CompanyRepository(CloudantClient cloudantClient) {
        this.database = cloudantClient.database("company", true);
    }

    public void save(InternshipCompany company) {
        database.save(company);
    }
    public void update(InternshipCompany company){
        System.out.println("company id in repository is: " + company.getId());
        database.update(company);
    }
    public List<InternshipCompany> findAll() {
        return database.findByIndex("{}", InternshipCompany.class);
    }

    public InternshipCompany findById(String id) {
        return database.find(InternshipCompany.class, id);
    }

    public void delete(String id) {
        InternshipCompany company = findById(id);
        database.remove(company);
    }
}
