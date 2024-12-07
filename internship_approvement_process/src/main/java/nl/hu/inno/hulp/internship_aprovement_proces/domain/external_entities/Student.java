package nl.hu.inno.hulp.internship_aprovement_proces.domain.external_entities;

import jakarta.persistence.Embeddable;


public class Student {
    private String id;
    private String name;
    private String email;

    protected Student(){

    }

    public Student(String  id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }



    public String  getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }


}
