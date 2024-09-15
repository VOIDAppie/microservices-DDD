package nl.hu.inno.hulp.monoliet.schoolactivities.domain;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class SchoolActivity {

    @Id
    @GeneratedValue
    private Long id;

    @OneToMany(cascade = CascadeType.ALL)
    private List<Activity> activities = new ArrayList<>();

    protected SchoolActivity() {
    }

    public void addSchoolActivity(Activity activity) {
        if (!this.activities.contains(activity)) {
            this.activities.add(activity);
        }
    }

    public Long getId() {
        return id;
    }

    public List<Activity> getActivities() {
        return activities;
    }
}
