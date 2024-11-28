package nl.hu.inno.hulp.internship_aprovement_proces.data;

import nl.hu.inno.hulp.internship_aprovement_proces.domain.ProposalForm;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProposalFormRepository extends JpaRepository<ProposalForm, Long> {
}
