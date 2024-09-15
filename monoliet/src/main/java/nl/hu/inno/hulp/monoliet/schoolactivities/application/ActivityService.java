package nl.hu.inno.hulp.monoliet.schoolactivities.application;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import nl.hu.inno.hulp.monoliet.schoolactivities.activity_types_enumeration.ActivityType;
import nl.hu.inno.hulp.monoliet.schoolactivities.data.ActivityRepository;
import nl.hu.inno.hulp.monoliet.schoolactivities.data.StudentRepository;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Activity;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.School;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Validated
@Service
@Transactional
public class ActivityService {

    private final ActivityRepository activityRepository;
    private final StudentRepository studentRepository;

    @Autowired
    public ActivityService(ActivityRepository activityRepository, StudentRepository studentRepository) {
        this.activityRepository = activityRepository;
        this.studentRepository = studentRepository;
    }

    public void createActivity(Long studentId, String action) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new EntityNotFoundException("Student not found"));
        Activity activity = new Activity(student, action);

        School school = student.getSchool();
        school.getActivities().add(activity);

        activityRepository.save(activity);
    }

//    public List<Activity> getAllActivitiesBySchool(Long id) {
//        School school = schoolService.getSchool(id);
//        return school.getActivities();
//    }
}
