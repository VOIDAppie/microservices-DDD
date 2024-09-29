package nl.hu.inno.hulp.monoliet.Vacancies.application.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;

public class StudentIdRequest {
    private Long id;

    // Constructor, getters, and setters
    public StudentIdRequest() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

}
