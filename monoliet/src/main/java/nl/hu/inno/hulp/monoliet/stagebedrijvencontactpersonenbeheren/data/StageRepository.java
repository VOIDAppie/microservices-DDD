package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.data;

import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Adress;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.StageBedrijf;
import org.springframework.data.jpa.repository.JpaRepository;
public interface StageRepository extends JpaRepository<StageBedrijf, Long> {
}
