package nl.hu.inno.hulp.monoliet.schoolactivities.application;

import jakarta.transaction.Transactional;
import nl.hu.inno.hulp.monoliet.schoolactivities.activity_types_enumeration.ActivityType;
import nl.hu.inno.hulp.monoliet.schoolactivities.data.ActivityRepository;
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

    private final SchoolService schoolService;

    @Autowired
    public ActivityService(ActivityRepository activityRepository, SchoolService schoolService) {
        this.activityRepository = activityRepository;
        this.schoolService = schoolService;
    }

    public void createActivity(School school, Student student, ActivityType typeOfAction) {
        Activity activity = new Activity(student, typeOfAction);
        activityRepository.save(activity);
    }

    public List<Activity> getAllActivitiesBySchool(Long id) {
        School school = schoolService.getSchool(id);
        return school.getActivities();
    }
}
