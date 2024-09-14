package nl.hu.inno.hulp.monoliet.internship_aprovement_proces.data;

import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.ProposalForm;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProposalFormRepository extends JpaRepository<ProposalForm, Long> {
}
