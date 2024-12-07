package nl.hu.inno.hulp.internship_aprovement_proces.data;

import nl.hu.inno.hulp.internship_aprovement_proces.domain.Client;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ClientRepository extends MongoRepository<Client, String> {
}
