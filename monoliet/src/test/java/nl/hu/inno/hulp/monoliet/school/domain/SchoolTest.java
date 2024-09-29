package nl.hu.inno.hulp.monoliet.school.domain;

import nl.hu.inno.hulp.monoliet.Vacancies.domain.Internship;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Adress;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.School;
import nl.hu.inno.hulp.monoliet.Vacancies.domain.Vacancy;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SchoolTest {

    @Test
    void countInternships() {
        int expected = 2;
        List<Internship> internshipsForSchool1 = new ArrayList<>(Arrays.asList(new Internship("name", "desc"), new Internship("name", "desc")));
        Adress commonAdress = new Adress("Main Street", 123, "Springfield", "USA", "12345");
        School school = new School("School-1", commonAdress, internshipsForSchool1);

        int actual = school.countInternships();

        assertEquals(expected, actual);
    }

    @Test
    void countInternshipsOffSchoolWithoutInternships() {
        int expected = 0;
        Adress commonAdress = new Adress("Main Street", 123, "Springfield", "USA", "12345");
        School school = new School("School-1", commonAdress);

        int actual = school.countInternships();

        assertEquals(expected, actual);
    }

}