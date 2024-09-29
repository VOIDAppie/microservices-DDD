package nl.hu.inno.hulp.monoliet.Vacancies.application.DTO;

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
