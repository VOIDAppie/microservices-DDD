package nl.hu.inno.hulp.monoliet.internship_aprovement_proces.data;

import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
