package nl.hu.inno.hulp;

import nl.hu.inno.hulp.schoolactivities.data.interfaces.ActivityRepository;
import nl.hu.inno.hulp.schoolactivities.data.interfaces.SchoolRepository;
import nl.hu.inno.hulp.schoolactivities.data.interfaces.StudentRepository;
import nl.hu.inno.hulp.schoolactivities.domain.*;
import nl.hu.inno.hulp.schoolactivities.domain.valueObjects.Adress;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class DummyDataRunner implements CommandLineRunner {

    private final SchoolRepository schoolRepository;

    private final StudentRepository studentRepository;

    private final ActivityRepository activityRepository;

    public DummyDataRunner(SchoolRepository schoolRepository, StudentRepository studentRepository, ActivityRepository activityRepository) {
        this.schoolRepository = schoolRepository;
        this.studentRepository = studentRepository;
        this.activityRepository = activityRepository;
    }

    @Override
    public void run(String... args) {

        Adress commonAdress = new Adress("Main Street", 123, "Springfield", "USA", "12345");

        Student inter1 = new Student("1", "1", "@");
        Student inter2 = new Student("2", "2", "@");
        Student inter3 = new Student("3", "3", "@");
        Student inter4 = new Student("4", "4", "@");
        Student inter5 = new Student("5", "5", "@");
        Student inter6 = new Student("6", "6", "@");

        List<Student> studentsForSchool1 = new ArrayList<>(Arrays.asList(inter1, inter2, inter5));
        List<Student> studentsForSchool2 = new ArrayList<>(Arrays.asList(inter3, inter4, inter6));


        School school1 = new School("1", "School-1", commonAdress);
        School school2 = new School("2", "School-2", commonAdress);

        Activity activity1 = new Activity("1", inter1, "1");
        Activity activity2 = new Activity("2", inter2, "2");
        Activity activity3 = new Activity("3", inter3, "3");
        Activity activity4 = new Activity("4", inter4, "4");
        Activity activity5 = new Activity("5", inter5, "5");
        Activity activity6 = new Activity("6", inter6, "6");

        List<Activity> activitiesSchool1 = new ArrayList<>(Arrays.asList(activity1, activity2, activity3));
        List<Activity> activitiesSchool2 = new ArrayList<>(Arrays.asList(activity4, activity5, activity6));

        for (int i=0; i< studentsForSchool1.size(); i++) {
            Student student = studentsForSchool1.get(i);
            Activity activity = activitiesSchool1.get(i);

            school1.addStudent(student);
            school1.addActivity(activity);

            student.addInternship(new Internship("A", "A", school1.getId(), student.getId()));
            this.studentRepository.save(student);
            this.activityRepository.save(activity);
        }

        for (int i=0; i< studentsForSchool2.size(); i++) {
            Student student = studentsForSchool2.get(i);
            Activity activity = activitiesSchool2.get(i);

            school2.addStudent(student);
            school2.addActivity(activity);

            student.addInternship(new Internship("A", "A", school2.getId(), student.getId()));
            this.studentRepository.save(student);
            this.activityRepository.save(activity);
        }

        this.schoolRepository.save(school1);
        this.schoolRepository.save(school2);
    }
}

