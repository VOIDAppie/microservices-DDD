package nl.hu.inno.hulp.monoliet.school.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class SchoolActivity {

    @Id
    @GeneratedValue
    private Long id;

    @OneToOne
    private School school;

    public SchoolActivity(School school) {
        this.school = school;
    }

    protected SchoolActivity() {
    }


}
