package nl.hu.inno.hulp.progressOverview.domain;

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
    private final @Id Long internshipId;
    private final Long internId;

    @OneToMany
    @Cascade(CascadeType.ALL)
    private List<InternLog> internLogs = new ArrayList<>();

    protected Internship(){
        this.internshipId = 0L;
        this.internId = 0L;
    }

    public Internship(Long internshipId, Long internId) {
        this.internshipId = internshipId;
        this.internId = internId;
    }

    public void addInternLog(InternLog internLog){
        if (internLog!= null){
            internLogs.add(internLog);
        }
    }

    public Optional<InternLog> getInternLogById(Long logId){
        return internLogs.stream()
                .filter(
                        internLog -> internLog.getId().equals(logId)
                ).findFirst();
    }

    public Long getInternshipId() {
        return internshipId;
    }

    public Long getInternId() {
        return internId;
    }

    public List<InternLog> getInternLogs() {
        return internLogs.stream().toList();
    }
}
