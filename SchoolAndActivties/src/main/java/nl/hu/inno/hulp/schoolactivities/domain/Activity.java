package nl.hu.inno.hulp.schoolactivities.domain;

import jakarta.persistence.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

import java.time.LocalDate;
import java.time.LocalTime;

@Document
public class Activity {

    @Id
    private String id;

    @DocumentReference
    private Student student;

    private LocalDate date;

    private LocalTime time;

    private String typeOfAction;

    private double price;


    public Activity(Student student, String typeOfAction) {
        this.student = student;
        this.date = LocalDate.now();
        this.time = LocalTime.now().withNano(0);
        this.typeOfAction = typeOfAction;
        this.price = this.setPriceBasedOnAction(typeOfAction);
    }

    public Activity(String id, Student student, String typeOfAction) {
        this.id = id;
        this.student = student;
        this.date = LocalDate.now();
        this.time = LocalTime.now().withNano(0);
        this.typeOfAction = typeOfAction;
        this.price = this.setPriceBasedOnAction(typeOfAction);
    }

    protected Activity() {

    }

    public double setPriceBasedOnAction(String action) {
        return switch (action) {
            case "viewed_progress" -> 5.0;
            case "created_progress", "Sign_proposal" -> 10.0;
            case "updated_progress" -> 7.0;
            case "Submit_proposal" -> 15.0;
            case "Approve_proposal" -> 20.0;
            case "created_progress_review" -> 12.0;
            case "get_progress_review" -> 8.0;
            default -> 0.0;
        };
    }


    public String getId() {
        return id;
    }

    public Student getStudent() {
        return student;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }

    public String getTypeOfAction() {
        return typeOfAction;
    }

    public double getPrice() {
        return price;
    }


}
