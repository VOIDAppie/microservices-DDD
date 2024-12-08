package nl.hu.inno.hulp.data;


import com.cloudant.client.api.CloudantClient;
import com.cloudant.client.api.Database;
import com.google.gson.JsonObject;
import nl.hu.inno.hulp.domain.InternshipCompany;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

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
        if (company.getId() == null || company.getRevision() == null) {
            throw new IllegalArgumentException("Document must have an ID and revision to update.");
        }
        database.update(company);
    }
    public List<InternshipCompany> findAll() {
        return database.findByIndex("{}", InternshipCompany.class);
    }

    public InternshipCompany findById(String id) {
        InternshipCompany company = database.find(InternshipCompany.class, id);
        System.out.println("Deserialized Company: " + company);
        System.out.println("ID: " + company.getId());
        System.out.println("Revision: " + company.getRevision());
        return company;
    }

    public void delete(String id) {
        InternshipCompany company = findById(id);
        database.remove(company);
    }
}
