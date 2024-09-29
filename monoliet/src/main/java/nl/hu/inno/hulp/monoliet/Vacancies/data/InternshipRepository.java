package nl.hu.inno.hulp.monoliet.Vacancies.data;

import nl.hu.inno.hulp.monoliet.Vacancies.domain.InternshipCompany;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InternshipRepository extends JpaRepository<InternshipCompany, Long> {
}
