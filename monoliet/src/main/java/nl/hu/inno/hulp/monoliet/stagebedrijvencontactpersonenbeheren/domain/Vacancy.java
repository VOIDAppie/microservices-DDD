package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
public class Vacancy {
    @Id
    @GeneratedValue
    private Long id;
    private String name;

    private String internshipCompanyName;
    @OneToOne(cascade = CascadeType.ALL)
    private Internship internship;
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

    public Vacancy(String name, String vacancyType, Date startInternship,
                   Date finishInternship, String trainingStructure, String course,
                   String HU_semester, String ICT_major, String academic_year, List<String> work_days) {
        this.name = name;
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

    public Vacancy() {

    }

    public void setData(String name, Internship internship, String vacancyType, Date startInternship,
                        Date finishInternship, String trainingStructure, String course,
                        String HU_semester, String ICT_major, String academic_year, List<String> work_days) {
        this.name = name;
        this.internship = internship;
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

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getInternshipCompany() {
        return internshipCompanyName;
    }

    public void setInternshipCompany(String internshipCompany) {
        this.internshipCompanyName = internshipCompany;
    }

    public Internship getInternshipTask() {
        return internship;
    }

    public String getVacancyType() {
        return vacancyType;
    }

    public Date getStartInternship() {
        return startInternship;
    }

    public Date getFinishInternship() {
        return finishInternship;
    }

    public String getTrainingStructure() {
        return trainingStructure;
    }

    public String getCourse() {
        return course;
    }

    public String getHU_semester() {
        return HU_semester;
    }

    public String getICT_major() {
        return ICT_major;
    }

    public String getAcademic_year() {
        return academic_year;
    }

    public List<String> getWork_days() {
        return work_days;
    }
}