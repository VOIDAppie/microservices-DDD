package nl.hu.inno.hulp.data.readOnly.DTO;

public class StudentDTO {

        private String id;
        private String name;
        private String email;
        private String schoolId;

    public StudentDTO(String id, String name, String email, String schoolId) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.schoolId = schoolId;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getSchoolId() {
        return schoolId;
    }
}
