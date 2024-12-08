package nl.hu.inno.hulp.schoolactivities.data.interfaces;


import nl.hu.inno.hulp.schoolactivities.domain.School;
import nl.hu.inno.hulp.schoolactivities.domain.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SchoolRepository extends MongoRepository<School, String> {
}
