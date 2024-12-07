package nl.hu.inno.hulp.application.DTO.requests;

public class StudentIdRequest {

    private String studentId;

    public StudentIdRequest() {
    }

    public StudentIdRequest(String studentId) {
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId;
    }
}
