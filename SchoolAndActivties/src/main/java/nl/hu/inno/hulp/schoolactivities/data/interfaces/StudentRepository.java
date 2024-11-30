package nl.hu.inno.hulp.schoolactivities.data.interfaces.mongo;

import nl.hu.inno.hulp.schoolactivities.domain.Student;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StudentRepository extends MongoRepository<Student, Long> {

}
