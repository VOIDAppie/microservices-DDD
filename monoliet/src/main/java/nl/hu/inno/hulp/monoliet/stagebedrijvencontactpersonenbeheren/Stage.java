package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public class Stage {
    private LocalDate startInternship;
    private LocalDate finishInternship;
    private String trainingStructure;
    private String course;
    private String HU_semester;
    private String ICT_major;
    private Date academic_year;
    private List<String> work_days;

    public Stage(LocalDate startInternship, LocalDate finishInternship,
                 String trainingStructure, String course, String HU_semester,
                 String ICT_major, Date academic_year, List<String> work_days) {
        this.startInternship = startInternship;
        this.finishInternship = finishInternship;
        this.trainingStructure = trainingStructure;
        this.course = course;
        this.HU_semester = HU_semester;
        this.ICT_major = ICT_major;
        this.academic_year = academic_year;
        this.work_days = work_days;
    }
}