package nl.hu.inno.hulp.schoolactivities.domain.fakeEntities;

import java.util.Date;

public class FakeVacancy
{
    long id;
    String name;
    String internshipCompanyName;
    String internshipTaskName;
    String vacancyType;
    Date startInternship;
    Date finishInternship;
    String trainingStructure;
    String course;
    String HU_semester;
    String ICT_major;
    String academic_year;

    public FakeVacancy(long id, String name, String internshipCompanyName, String internshipTaskName, String vacancyType, Date startInternship, Date finishInternship, String trainingStructure, String course, String HU_semester, String ICT_major, String academic_year) {
        this.id = id;
        this.name = name;
        this.internshipCompanyName = internshipCompanyName;
        this.internshipTaskName = internshipTaskName;
        this.vacancyType = vacancyType;
        this.startInternship = startInternship;
        this.finishInternship = finishInternship;
        this.trainingStructure = trainingStructure;
        this.course = course;
        this.HU_semester = HU_semester;
        this.ICT_major = ICT_major;
        this.academic_year = academic_year;
    }

    public FakeVacancy() {
    }
}
