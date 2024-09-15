package nl.hu.inno.hulp.monoliet.schoolactivities.data;

import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
