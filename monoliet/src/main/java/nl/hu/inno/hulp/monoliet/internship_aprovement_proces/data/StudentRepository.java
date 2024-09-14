package nl.hu.inno.hulp.monoliet.internship_aprovement_proces.data;

import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
