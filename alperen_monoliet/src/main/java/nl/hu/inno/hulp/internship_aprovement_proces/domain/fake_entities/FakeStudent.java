package nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities;

public class FakeStudent {
    private Long student_id;
    private String name;
    private String email;

    protected FakeStudent(){

    }

    public FakeStudent(Long student_id, String name, String email) {
        this.student_id = student_id;
        this.name = name;
        this.email = email;
    }

    public Long getStudent_id() {
        return student_id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
