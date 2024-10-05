package nl.hu.inno.hulp.data.readOnly.DTO;

public class StudentDTO {

        private Long id;
        private String name;
        private String email;
        private Long schoolId;

    public StudentDTO(Long id, String name, String email, Long schoolId) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.schoolId = schoolId;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Long getSchoolId() {
        return schoolId;
    }
}
