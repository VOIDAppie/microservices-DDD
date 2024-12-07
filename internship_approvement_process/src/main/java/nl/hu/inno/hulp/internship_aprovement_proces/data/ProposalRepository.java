package nl.hu.inno.hulp.internship_aprovement_proces.data;

import nl.hu.inno.hulp.internship_aprovement_proces.domain.Proposal;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProposalRepository extends MongoRepository<Proposal, String> {
}
