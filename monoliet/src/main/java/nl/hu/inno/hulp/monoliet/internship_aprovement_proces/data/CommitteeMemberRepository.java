package nl.hu.inno.hulp.monoliet.internship_aprovement_proces.data;

import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.CommitteeMember;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommitteeMemberRepository extends JpaRepository<CommitteeMember, Long> {
}
