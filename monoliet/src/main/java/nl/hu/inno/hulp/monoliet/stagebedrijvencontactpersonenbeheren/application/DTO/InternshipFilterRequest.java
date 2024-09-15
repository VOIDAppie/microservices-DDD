package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.application.DTO;

import java.util.Date;

public class InternshipFilterRequest {
    private String name;
    private String internshipCompanyName;
    private String internshipTaskName;
    private String vacancyType;
    private Date startInternship;
    private Date finishInternship;
    private String trainingStructure;
    private String course;
    private String HU_semester;
    private String ICT_major;
    private String academic_year;


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getInternshipCompanyName() {
        return internshipCompanyName;
    }

    public void setInternshipCompanyName(String internshipCompanyName) {
        this.internshipCompanyName = internshipCompanyName;
    }

    public String getInternshipTaskName() {
        return internshipTaskName;
    }

    public void setInternshipTaskName(String internshipTaskName) {
        this.internshipTaskName = internshipTaskName;
    }

    public String getVacancyType() {
        return vacancyType;
    }

    public void setVacancyType(String vacancyType) {
        this.vacancyType = vacancyType;
    }

    public Date getStartInternship() {
        return startInternship;
    }

    public void setStartInternship(Date startInternship) {
        this.startInternship = startInternship;
    }

    public Date getFinishInternship() {
        return finishInternship;
    }

    public void setFinishInternship(Date finishInternship) {
        this.finishInternship = finishInternship;
    }

    public String getTrainingStructure() {
        return trainingStructure;
    }

    public void setTrainingStructure(String trainingStructure) {
        this.trainingStructure = trainingStructure;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getHU_semester() {
        return HU_semester;
    }

    public void setHU_semester(String HU_semester) {
        this.HU_semester = HU_semester;
    }

    public String getICT_major() {
        return ICT_major;
    }

    public void setICT_major(String ICT_major) {
        this.ICT_major = ICT_major;
    }

    public String getAcademic_year() {
        return academic_year;
    }

    public void setAcademic_year(String academic_year) {
        this.academic_year = academic_year;
    }
}
