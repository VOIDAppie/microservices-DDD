//package nl.hu.inno.hulp.monoliet.schoolactivities.domain;
//
//import com.fasterxml.jackson.annotation.JsonBackReference;
//import jakarta.persistence.*;
//import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Stage;
//
//import java.util.ArrayList;
//import java.util.List;
//
//@Entity
//public class StudentSchoolActivities {
//    @Id
//    @GeneratedValue
//    private Long id;
//
//    @ManyToOne
//    @JsonBackReference
//    private School school;
//
//    @OneToMany(cascade = CascadeType.ALL)
//    private List<Stage> stages;
//
//    public StudentSchoolActivities() {
//        this.stages = new ArrayList<>();
//    }
//
//    public StudentSchoolActivities(School school) {
//        this.school = school;
//    }
//
//    public void performActivityOne() {
//        school.registerActivity(this.id, "ACTION-1");
//    }
//
//    public void performActivityTwo() {
//        school.registerActivity(this.id, "ACTION-2");
//    }
//
//    public Long getId() {
//        return id;
//    }
//
//    public School getSchool() {
//        return school;
//    }
//
//    public void setSchool(School school) {
//        this.school = school;
//    }
//
//    public void addStage(Stage stage) {
//        this.stages.add(stage);
//    }
//
//    public Stage getStage(Long stageId) {
//        List<Stage> correctStage = this.stages.stream()
//                .filter(stage -> (
//                        stage.getId().equals(stageId)
//                        )).toList();
//
//        return correctStage.get(0);
//    }
//
//    public List<Stage> getStages() {
//        return stages;
//    }
//}
