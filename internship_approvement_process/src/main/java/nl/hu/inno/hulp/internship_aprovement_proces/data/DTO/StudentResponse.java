package nl.hu.inno.hulp.internship_aprovement_proces.data.DTO;

public class StudentResponse {
    private String id;
    private String name;
    private String email;

    public StudentResponse(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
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
}
