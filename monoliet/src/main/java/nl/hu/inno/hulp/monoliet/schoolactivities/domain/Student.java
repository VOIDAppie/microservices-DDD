package nl.hu.inno.hulp.monoliet.schoolactivities.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Stage;

import java.util.List;

@Entity
public class Student {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    @JsonBackReference
    private School school;

    @OneToMany(cascade = CascadeType.ALL)
    private List<Stage> stages;

    public Student() {
    }

    public void addStage(Stage stage) {
        this.stages.add(stage);
    }

    public Stage getStage(Long stageId) {
        List<Stage> correctStage = this.stages.stream()
                .filter(stage -> (
                        stage.getId().equals(stageId)
                )).toList();

        return correctStage.get(0);
    }

    public List<Stage> getStages() {
        return stages;
    }

    public Student(School school) {
        this.school = school;
    }


    public Long getId() {
        return id;
    }

    public School getSchool() {
        return school;
    }

    public void setSchool(School school) {
        this.school = school;
    }
}
