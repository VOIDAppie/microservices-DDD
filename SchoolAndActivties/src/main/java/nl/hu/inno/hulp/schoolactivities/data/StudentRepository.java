package nl.hu.inno.hulp.schoolactivities.data;


import nl.hu.inno.hulp.schoolactivities.domain.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
