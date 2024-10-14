package nl.hu.inno.hulp.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class VacancyTest {

    private Vacancy vacancy;
    private List<String> workDays;

    @BeforeEach
    void setUp() {
        workDays = Arrays.asList("Monday", "Wednesday", "Friday");
        vacancy = new Vacancy(
                "Software Internship",
                "Full-Time",
                new Date(),
                new Date(),
                "On-Site",
                "Computer Science",
                "Semester 1",
                "ICT",
                "2023/2024",
                workDays
        );
    }

    @Test
    @DisplayName("Useless tests for the constructor and getters")
    void testConstructorAndGetters() {
        assertEquals("Software Internship", vacancy.getName());
        assertEquals("Full-Time", vacancy.getVacancyType());
        assertEquals("On-Site", vacancy.getTrainingStructure());
        assertEquals("Computer Science", vacancy.getCourse());
        assertEquals("Semester 1", vacancy.getHU_semester());
        assertEquals("ICT", vacancy.getICT_major());
        assertEquals("2023/2024", vacancy.getAcademic_year());
        assertEquals(workDays, vacancy.getWork_days());
    }
}