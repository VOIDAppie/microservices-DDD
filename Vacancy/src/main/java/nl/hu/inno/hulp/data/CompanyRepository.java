package nl.hu.inno.hulp.data;


import nl.hu.inno.hulp.domain.InternshipCompany;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<InternshipCompany, Long> {
}
