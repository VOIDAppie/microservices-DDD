package nl.hu.inno.hulp.schoolactivities.data.interfaces;


import nl.hu.inno.hulp.schoolactivities.domain.Activity;
import nl.hu.inno.hulp.schoolactivities.domain.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ActivityRepository extends MongoRepository<Activity, String> {
    List<Activity> findActivitiesByStudent(Student student);
}
