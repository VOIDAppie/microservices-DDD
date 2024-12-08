package nl.hu.inno.hulp.schoolactivities.domain;

import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document
public class Bill {

    private double totalAmount;

    private final School school;

    public Bill(School school) {
        this.school = school;
        this.totalAmount = this.calculateTotalAmount();
    }

    public double calculateTotalAmount() {
        List<Activity> activities = school.getActivities();
        double total = 0.0;
        for (Activity activity : activities) {
            total += activity.getPrice();
        }
        return total;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public School getSchool() {
        return school;
    }
}
