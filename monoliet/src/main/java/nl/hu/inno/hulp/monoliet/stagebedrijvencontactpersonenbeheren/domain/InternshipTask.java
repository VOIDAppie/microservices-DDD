package nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class InternshipTask {

    @Id
    @GeneratedValue
    private Long id;
    private String naam;
    private String description;
    private String flowDescriptionStudent;
    private String flowDescriptionAssessor;
    private InternshipProgress internshipProgress;

    public InternshipTask(String naam, String description) {
        this.naam = naam;
        this.description = description;
    }

    public InternshipTask() {

    }

    public String getNaam() {
        return naam;
    }

    public void setFlowDescriptionStudent(String flowDescriptionStudent) {
        this.flowDescriptionStudent = flowDescriptionStudent;
    }

    public void setFlowDescriptionAssessor(String flowDescriptionAssessor) {
        this.flowDescriptionAssessor = flowDescriptionAssessor;
    }

    public void setInternshipProgress(InternshipProgress internshipProgress) {
        this.internshipProgress = internshipProgress;
    }

    public String getDescription() {
        return description;
    }

    public String getFlowDescriptionStudent() {
        return flowDescriptionStudent;
    }

    public String getFlowDescriptionAssessor() {
        return flowDescriptionAssessor;
    }

    public InternshipProgress getInternshipProgress() {
        return internshipProgress;
    }
}
