package nl.hu.inno.hulp.monoliet;

import nl.hu.inno.hulp.monoliet.schoolactivities.data.SchoolRepository;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Adress;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Internship;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.School;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.StudentSchoolActivities;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class DummyDataRunner implements CommandLineRunner {

    private final SchoolRepository schoolRepository;

    @Autowired
    public DummyDataRunner(SchoolRepository schoolRepository) {
        this.schoolRepository = schoolRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        List<Internship> internshipsForSchool1 = new ArrayList<>(Arrays.asList(new Internship(), new Internship()));
        List<Internship> internshipsForSchool2 = new ArrayList<>(Arrays.asList(new Internship(), new Internship()));

        StudentSchoolActivities studentSchoolActivities1 = new StudentSchoolActivities();
        StudentSchoolActivities studentSchoolActivities2 = new StudentSchoolActivities();
        StudentSchoolActivities studentSchoolActivities3 = new StudentSchoolActivities();
        StudentSchoolActivities studentSchoolActivities4 = new StudentSchoolActivities();

        List<StudentSchoolActivities> studentsForSchool1 = new ArrayList<>(Arrays.asList(studentSchoolActivities1, studentSchoolActivities2));
        List<StudentSchoolActivities> studentsForSchool2 = new ArrayList<>(Arrays.asList(studentSchoolActivities3, studentSchoolActivities4));

        Adress commonAdress = new Adress("Main Street", 123, "Springfield", "USA", "12345");

        School school1 = new School("School-1", commonAdress, internshipsForSchool1, studentsForSchool1);
        School school2 = new School("School-2", commonAdress, internshipsForSchool2, studentsForSchool2);

        for (StudentSchoolActivities s : studentsForSchool1) {
            s.setSchool(school1);
        }

        for (StudentSchoolActivities s : studentsForSchool2) {
            s.setSchool(school2);
        }

        studentSchoolActivities1.performActivityOne();
        studentSchoolActivities1.performActivityOne();
        studentSchoolActivities1.performActivityTwo();

        studentSchoolActivities2.performActivityTwo();



        this.schoolRepository.save(school1);
        this.schoolRepository.save(school2);

    }
}
