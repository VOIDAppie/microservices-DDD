package nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities;

import jakarta.persistence.Embeddable;

@Embeddable
public class FakeStudent {
    private Long studentId;
    private String name;
    private String email;

    protected FakeStudent(){

    }

    public FakeStudent(Long studentId, String name, String email) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
    }

    public Long getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
