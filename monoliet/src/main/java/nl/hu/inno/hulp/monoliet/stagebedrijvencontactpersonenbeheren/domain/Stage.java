package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Entity
public class Stage {
    @Id
    @GeneratedValue
    private Long id;
    private String name;

    @OneToOne(cascade = CascadeType.ALL)
    private StageOpdracht stageOpdracht;
    private String vacancyType;
    private Date startInternship;
    private Date finishInternship;
    private String trainingStructure;
    private String course;
    private String HU_semester;
    private String ICT_major;
    private String academic_year;

    @ElementCollection
    private List<String> work_days;

    public Stage(String name, StageOpdracht stageOpdracht, String vacancyType, Date startInternship,
                 Date finishInternship, String trainingStructure, String course,
                 String HU_semester, String ICT_major, String academic_year, List<String> work_days) {
        this.name = name;
        this.stageOpdracht = stageOpdracht;
        this.vacancyType = vacancyType;
        this.startInternship = startInternship;
        this.finishInternship = finishInternship;
        this.trainingStructure = trainingStructure;
        this.course = course;
        this.HU_semester = HU_semester;
        this.ICT_major = ICT_major;
        this.academic_year = academic_year;
        this.work_days = work_days;
    }

    public Stage() {

    }

    public void setData(String name, StageOpdracht stageOpdracht, String vacancyType, Date startInternship,
                        Date finishInternship, String trainingStructure, String course,
                        String HU_semester, String ICT_major, String academic_year, List<String> work_days) {
        this.name = name;
        this.stageOpdracht = stageOpdracht;
        this.vacancyType = vacancyType;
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