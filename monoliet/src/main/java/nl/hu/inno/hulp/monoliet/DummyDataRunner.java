package nl.hu.inno.hulp.monoliet;

import nl.hu.inno.hulp.monoliet.school.Internship;
import nl.hu.inno.hulp.monoliet.school.application.SchoolService;
import nl.hu.inno.hulp.monoliet.school.data.SchoolRepository;
import nl.hu.inno.hulp.monoliet.school.domain.School;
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

        Adress commonAdress = new Adress("Main Street", 123, "Springfield", "USA", "12345");

        School school1 = new School("School-1", commonAdress, internshipsForSchool1);
        School school2 = new School("School-2", commonAdress, internshipsForSchool2);

        this.schoolRepository.save(school1);
        this.schoolRepository.save(school2);

    }
}
