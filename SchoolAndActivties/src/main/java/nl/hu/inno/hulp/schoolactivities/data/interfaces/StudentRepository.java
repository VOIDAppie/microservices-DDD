package nl.hu.inno.hulp.schoolactivities.data.interfaces;

import nl.hu.inno.hulp.schoolactivities.domain.Activity;
import nl.hu.inno.hulp.schoolactivities.domain.Student;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface StudentRepository extends MongoRepository<Student, String> {

    @Query("{}")
    List<Activity> getStudentActivities(String id);

}
