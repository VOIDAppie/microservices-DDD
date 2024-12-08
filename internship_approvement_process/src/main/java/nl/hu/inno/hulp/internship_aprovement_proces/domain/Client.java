package nl.hu.inno.hulp.internship_aprovement_proces.domain;


import jakarta.persistence.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
public class Client {
    @Id
    private String id;
    private String name;
    private String email;

    protected Client() {}

    public Client(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public Client(String id, String name, String email) {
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
