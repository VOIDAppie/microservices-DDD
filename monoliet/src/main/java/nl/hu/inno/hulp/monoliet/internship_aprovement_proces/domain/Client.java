package nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain;

import jakarta.persistence.*;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.proposal_enumeration.Role;

@Entity
public class Client {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private String email;
    @Enumerated
    @Column(nullable = false)
    private Role role;

    protected Client() {}

    public Client(String name, String email) {
        this.name = name;
        this.email = email;
        this.role = Role.CLIENT;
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

    public Role getRole() {
        return role;
    }
}
