package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.data;

import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.InternshipCompany;
import org.springframework.data.jpa.repository.JpaRepository;
public interface StageRepository extends JpaRepository<InternshipCompany, Long> {
}
