package nl.hu.inno.hulp.application.DTO;

public class StudentIdRequest {

    private Long studentId;

    public StudentIdRequest() {
    }

    public StudentIdRequest(Long studentId) {
        this.studentId = studentId;
    }

    public Long getStudentId() {
        return studentId;
    }
}
