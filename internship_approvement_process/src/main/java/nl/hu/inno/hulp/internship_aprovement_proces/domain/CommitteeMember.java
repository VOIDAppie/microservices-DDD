package nl.hu.inno.hulp.internship_aprovement_proces.domain;


import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.UUID;

@Document
public class CommitteeMember {
    @Id
    private String id;
    private String name;
    private String email;

    @Transient // Prop is proposal
    private static final String ID_PREFIX = "PROP-";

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

    private String generateId() {
        return ID_PREFIX + UUID.randomUUID();
    }

    public String  getId() {
        return id;
    }

    public String getName() {
        return name;
    }

}
