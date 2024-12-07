package nl.hu.inno.hulp.internship_aprovement_proces.data;

import nl.hu.inno.hulp.internship_aprovement_proces.domain.ProposalForm;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProposalFormRepository extends MongoRepository<ProposalForm, String> {
}
