package nl.hu.inno.hulp.internship_aprovement_proces.data;

import nl.hu.inno.hulp.internship_aprovement_proces.domain.CommitteeMember;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CommitteeMemberRepository extends MongoRepository<CommitteeMember, String> {
}
