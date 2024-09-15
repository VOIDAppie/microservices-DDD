package nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain;

import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.proposal_enumeration.Role;

@Entity
public class StudentInternshipApprovalProcess {
    @Id
    @GeneratedValue
    private Long Id;
    private String name;
    private String email;
    @Enumerated
    @Column(nullable = false)
    private Role role;

    // No-arg constructor for JSA (Op internet gevonden)
    protected StudentInternshipApprovalProcess() {

    }


    public StudentInternshipApprovalProcess(String name, String email) {
        this.name = name;
        this.email = email;
        this.role = Role.STUDENT;
    }

    public Long getId() {
        return Id;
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
