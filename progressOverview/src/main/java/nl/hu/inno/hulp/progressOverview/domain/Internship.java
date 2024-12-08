package nl.hu.inno.hulp.progressOverview.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Entity
public class Internship {
    @JsonProperty("_id")
    private final @Id String  internshipId;
    private final String  internId;

    private final String _rev;

    @OneToMany
    @Cascade(CascadeType.ALL)
    private final List<InternLog> internLogs = new ArrayList<>();

    @OneToMany
    @Cascade(CascadeType.ALL)
    private final List<ReviewerLog> reviewerLogs = new ArrayList<>();

    protected Internship(){
        this.internshipId = "0";
        this.internId = "0";
        this._rev = "";
    }

    public Internship(String  internshipId, String  internId) {
        this.internshipId = internshipId;
        this.internId = internId;
        this._rev="";
    }

    public void addInternLog(InternLog internLog){
        if (internLog != null && !internLogs.contains(internLog)){
            internLogs.add(internLog);
        }
    }

    public Optional<InternLog> getInternLogById(String  logId){
        return internLogs.stream()
                .filter(
                        internLog -> internLog.getId().equals(logId)
                ).findFirst();
    }

    public void addReviewerLog(ReviewerLog reviewerLog){
        if (reviewerLog != null && !reviewerLogs.contains(reviewerLog)){
            reviewerLogs.add(reviewerLog);
        }
    }

    public Optional<ReviewerLog> getReviewerLogById(String  logId){
        return reviewerLogs.stream()
                .filter(
                        reviewerLog -> reviewerLog.getId().equals(logId)
                ).findFirst();
    }

    public String  getInternshipId() {
        return internshipId;
    }

    public String  getInternId() {
        return internId;
    }

    public List<InternLog> getInternLogs() {
        return internLogs.stream().toList();
    }

    public List<ReviewerLog> getReviewerLogs() {
        return reviewerLogs.stream().toList();
    }

    @Override
    public String toString() {
        return "Internship{" +
                "internshipId='" + internshipId + '\'' +
                ", internId='" + internId + '\'' +
                ", _rev='" + _rev + '\'' +
                ", internLogs=" + internLogs +
                ", reviewerLogs=" + reviewerLogs +
                '}';
    }

    public String get_rev() {
        return _rev;
    }
}
