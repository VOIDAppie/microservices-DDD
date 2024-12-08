package nl.hu.inno.hulp.progressOverview.data.dto;

public class InternshipResponse {
    private String  id;

    private String name;
    private String description;

    private String  schoolId;
    private String  studentId;

    public InternshipResponse(String  id, String name, String description, String  schoolId, String  studentId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.schoolId = schoolId;
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String  getSchoolId() {
        return schoolId;
    }

    public String  getId() {
        return id;
    }
    public String  getStudentId(){
        return studentId;
    }
}