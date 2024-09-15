//package nl.hu.inno.hulp.monoliet;
//
//import nl.hu.inno.hulp.monoliet.schoolactivities.data.SchoolRepository;
//import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Adress;
//import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Internship;
//import nl.hu.inno.hulp.monoliet.schoolactivities.domain.School;
//import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Student;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.List;
//
//@Component
//public class DummyDataRunner implements CommandLineRunner {
//
//    private final SchoolRepository schoolRepository;
//
//    @Autowired
//    public DummyDataRunner(SchoolRepository schoolRepository) {
//        this.schoolRepository = schoolRepository;
//    }
//
//    @Override
//    public void run(String... args) throws Exception {
//
//        List<Internship> internshipsForSchool1 = new ArrayList<>(Arrays.asList(new Internship(), new Internship()));
//        List<Internship> internshipsForSchool2 = new ArrayList<>(Arrays.asList(new Internship(), new Internship()));
//
//        Student student1 = new Student();
//        Student student2 = new Student();
//        Student student3 = new Student();
//        Student student4 = new Student();
//
//        List<Student> studentsForSchool1 = new ArrayList<>(Arrays.asList(student1, student2));
//        List<Student> studentsForSchool2 = new ArrayList<>(Arrays.asList(student3, student4));
//
//        Adress commonAdress = new Adress("Main Street", 123, "Springfield", "USA", "12345");
//
//        School school1 = new School("School-1", commonAdress, internshipsForSchool1, studentsForSchool1);
//        School school2 = new School("School-2", commonAdress, internshipsForSchool2, studentsForSchool2);
//
//        for (Student s : studentsForSchool1) {
//            s.setSchool(school1);
//        }
//
//        for (Student s : studentsForSchool2) {
//            s.setSchool(school2);
//        }
//
//        student1.performActivityOne();
//        student1.performActivityOne();
//        student1.performActivityTwo();
//
//        student2.performActivityTwo();
//
//
//
//        this.schoolRepository.save(school1);
//        this.schoolRepository.save(school2);
//
//    }
//}
