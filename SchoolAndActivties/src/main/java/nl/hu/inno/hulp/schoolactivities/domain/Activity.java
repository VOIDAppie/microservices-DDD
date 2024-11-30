package nl.hu.inno.hulp.schoolactivities.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalTime;

// Toont alleen activiteit met typeOfAction (Wat is er gebeurd) maar niet perse door wie de actie is gedaan. Laat alleen zien dat het de Student betreft

@Document
public class Activity {

    @Id
    @GeneratedValue
    private String id;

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

    protected Activity() {

    }

    public double setPriceBasedOnAction(String action) {
        switch (action) {
            case "viewed_progress":
                return 5.0;
            case "created_progress":
            case "Sign_proposal":
                return 10.0;
            case "updated_progress":
                return 7.0;
            case "Submit_proposal":
                return 15.0;
            case "Approve_proposal":
                return 20.0;
            case "created_progress_review":
                return 12.0;
            case "get_progress_review":
                return 8.0;
            default:
                return 0.0;
        }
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
