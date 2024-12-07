package nl.hu.inno.hulp.schoolactivities.application;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import nl.hu.inno.hulp.schoolactivities.application.DTO.response.ActivityResponse;
import nl.hu.inno.hulp.schoolactivities.data.interfaces.ActivityRepository;
import nl.hu.inno.hulp.schoolactivities.data.interfaces.SchoolRepository;
import nl.hu.inno.hulp.schoolactivities.data.interfaces.StudentRepository;
import nl.hu.inno.hulp.schoolactivities.domain.Activity;
import nl.hu.inno.hulp.schoolactivities.domain.School;
import nl.hu.inno.hulp.schoolactivities.domain.Student;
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

    private final SchoolRepository schoolRepository;

    @Autowired
    public ActivityService(ActivityRepository activityRepository, StudentRepository studentRepository, SchoolRepository schoolRepository) {
        this.activityRepository = activityRepository;
        this.studentRepository = studentRepository;
        this.schoolRepository = schoolRepository;
    }

    public ActivityResponse createActivity(String studentId, String action) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new EntityNotFoundException("Student not found"));

        List<School> allSchools =  schoolRepository.findAll();
        Activity activity = new Activity(student, action);
        activityRepository.save(activity);

        School school = allSchools.stream()
                .filter(sc -> sc.getStudents().stream().anyMatch(s -> s.getId().equals(studentId)))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("School not found"));


        school.getActivities().add(activity);
        schoolRepository.save(school);
        return new ActivityResponse(activity.getId(), studentId, activity.getDate(), activity.getTime(), activity.getTypeOfAction()) ;
    }

//    public List<Activity> getAllActivitiesBySchool(String id) {
//        School school = schoolService.getSchool(id);
//        return school.getActivities();
//    }
}
