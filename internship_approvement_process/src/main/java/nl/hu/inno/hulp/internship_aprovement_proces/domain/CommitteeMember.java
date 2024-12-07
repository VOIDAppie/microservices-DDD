package nl.hu.inno.hulp.internship_aprovement_proces.domain;


import jakarta.persistence.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
public class CommitteeMember {
    @Id
    private String id;
    private String name;
    private String email;

    protected CommitteeMember() {
    }

    public CommitteeMember(String id, String email, String name) {
        this.id = id;
        this.email = email;
        this.name = name;
    }

    public CommitteeMember(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String  getId() {
        return id;
    }

    public String getName() {
        return name;
    }

}
