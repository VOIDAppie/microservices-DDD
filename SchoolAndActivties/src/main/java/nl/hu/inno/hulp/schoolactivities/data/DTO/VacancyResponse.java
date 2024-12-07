package nl.hu.inno.hulp.schoolactivities.data.DTO;

import java.util.Date;

public class VacancyResponse
{
    private String id;
    private String name;
    private String vacancyType;
    private Date startInternship;
    private Date finishInternship;
    private String trainingStructure;
    private String course;
    private String HU_semester;
    private String ICT_major;
    private String academic_year;

    private String internshipId;

    public VacancyResponse(String id, String name, String vacancyType, Date startInternship, Date finishInternship, String trainingStructure, String course, String HU_semester, String ICT_major, String academic_year, String internshipId) {
        this.id = id;
        this.name = name;
        this.vacancyType = vacancyType;
        this.startInternship = startInternship;
        this.finishInternship = finishInternship;
        this.trainingStructure = trainingStructure;
        this.course = course;
        this.HU_semester = HU_semester;
        this.ICT_major = ICT_major;
        this.academic_year = academic_year;
        this.internshipId = internshipId;
    }

    public VacancyResponse() {
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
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

    public String getInternshipId() {
        return internshipId;
    }

    @Override
    public String toString() {
        return "FakeVacancy{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", vacancyType='" + vacancyType + '\'' +
                ", startInternship=" + startInternship +
                ", finishInternship=" + finishInternship +
                ", trainingStructure='" + trainingStructure + '\'' +
                ", course='" + course + '\'' +
                ", HU_semester='" + HU_semester + '\'' +
                ", ICT_major='" + ICT_major + '\'' +
                ", academic_year='" + academic_year + '\'' +
                ", internshipId=" + internshipId +
                '}';
    }
}
