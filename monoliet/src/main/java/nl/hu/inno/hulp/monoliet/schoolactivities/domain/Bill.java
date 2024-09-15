package nl.hu.inno.hulp.monoliet.schoolactivities.domain;

import java.util.List;

public class Bill {

    private School school;

    private double totalAmount;

    public Bill(School school, int totalAmount) {
        this.school = school;
        this.totalAmount = totalAmount;
    }

    public void calculateBill() {
        List<Activity> activities = school.getActivities();
        for (Activity a : activities) {
            totalAmount += this.calculateCostOfActivity(a);
        }
    }

    public double calculateCostOfActivity(Activity activity) {
        String action = activity.getTypeOfAction();
        switch (action) {
            case "viewed_progress":
                return 5.0;
            case "created_progress", "Sign_proposal":
                return 10.0;
            case "updated_progress":
                return 7.0;
            case "Submit_proposal":
                return 15.0;
            case "Approve_proposal":
                return 20.0;
            default:
                return 0.0;
        }
    }
}
