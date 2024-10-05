package nl.hu.inno.hulp;

import nl.hu.inno.hulp.schoolactivities.data.SchoolRepository;
import nl.hu.inno.hulp.schoolactivities.data.StudentRepository;
import nl.hu.inno.hulp.schoolactivities.domain.Adress;
import nl.hu.inno.hulp.schoolactivities.domain.School;
import nl.hu.inno.hulp.schoolactivities.domain.Student;
import nl.hu.inno.hulp.schoolactivities.domain.fakeEntities.FakeInternship;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.*;

@Component
public class DummyDataRunner implements CommandLineRunner {

    private final SchoolRepository schoolRepository;

    private StudentRepository studentRepository;

    @Autowired
    public DummyDataRunner(SchoolRepository schoolRepository, StudentRepository studentRepository) {
        this.schoolRepository = schoolRepository;
        this.studentRepository = studentRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        List<FakeInternship> internshipsForSchool1 = new ArrayList<>(List.of(new FakeInternship(1L, "A", "A", 1L, 1L)));
        List<FakeInternship> internshipsForSchool2 = new ArrayList<>(List.of(new FakeInternship(2L, "A", "A", 2L, 1L)));


//        Student student1 = new Student();
//        Student student2 = new Student();
//        Student student3 = new Student();
//        Student student4 = new Student();

        Student inter1 = new Student("1", "@");
        Student inter2 = new Student("2", "@");
        Student inter3 = new Student("3", "@");
        Student inter4 = new Student("4", "@");
        Student inter5 = new Student("5", "@");
        Student inter6 = new Student("6", "@");



        List<Student> studentsForSchool1 = new ArrayList<>(Arrays.asList(inter1, inter2, inter5));
        List<Student> studentsForSchool2 = new ArrayList<>(Arrays.asList(inter3, inter4, inter6));

        this.studentRepository.save(inter1);
        this.studentRepository.save(inter2);
        this.studentRepository.save(inter3);
        this.studentRepository.save(inter4);
        this.studentRepository.save(inter5);
        this.studentRepository.save(inter6);

        Adress commonAdress = new Adress("Main Street", 123, "Springfield", "USA", "12345");

        School school1 = new School("School-1", commonAdress, internshipsForSchool1, null);
        School school2 = new School("School-2", commonAdress, internshipsForSchool2, null);

        this.schoolRepository.save(school1);
        this.schoolRepository.save(school2);

        for (Student s : studentsForSchool1) {
            s.setSchool(school1);
            this.studentRepository.save(s);
        }

        for (Student s : studentsForSchool2) {
            s.setSchool(school2);
            this.studentRepository.save(s);
        }
    }
}

