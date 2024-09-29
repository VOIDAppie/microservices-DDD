package nl.hu.inno.hulp.monoliet.Vacancies.domain;

import jakarta.persistence.*;
import nl.hu.inno.hulp.monoliet.Vacancies.domain.exceptions.InternshipCreationException;
import nl.hu.inno.hulp.monoliet.internship_aprovement_proces.domain.Proposal;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Student;

import java.util.Date;
import java.util.List;

@Entity
public class Vacancy {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    @OneToOne(cascade = CascadeType.ALL)
    private Internship internship;
    private String vacancyType;
    private Date startInternship;
    private Date finishInternship;
    private String trainingStructure;
    private String course;
    private String HU_semester;
    private String ICT_major;
    private String academic_year;

    @ElementCollection
    private List<String> work_days;

    public Vacancy(String name, String vacancyType, Date startInternship,
                   Date finishInternship, String trainingStructure, String course,
                   String HU_semester, String ICT_major, String academic_year, List<String> work_days) {
        this.name = name;
        this.vacancyType = vacancyType;
        this.startInternship = startInternship;
        this.finishInternship = finishInternship;
        this.trainingStructure = trainingStructure;
        this.course = course;
        this.HU_semester = HU_semester;
        this.ICT_major = ICT_major;
        this.academic_year = academic_year;
        this.work_days = work_days;
    }

    public Vacancy() {

    }
    public void setData(String name, Internship internship, String vacancyType, Date startInternship,
                        Date finishInternship, String trainingStructure, String course,
                        String HU_semester, String ICT_major, String academic_year, List<String> work_days) {
        this.name = name;
        this.vacancyType = vacancyType;
        this.startInternship = startInternship;
        this.finishInternship = finishInternship;
        this.trainingStructure = trainingStructure;
        this.course = course;
        this.HU_semester = HU_semester;
        this.ICT_major = ICT_major;
        this.academic_year = academic_year;
        this.work_days = work_days;
    }
    public Internship createInternship(Student student, List<Proposal> allProposals) throws InternshipCreationException {

        Proposal proposal = null;

        //Find out if the proposal exists with the studentId and vacancyId
        for (Proposal possibleProposal : allProposals) {
            if (possibleProposal.getIntern().getId().equals(student.getId()))
//                    && possibleProposal.getInternship().equals(id))
            {
                proposal = possibleProposal;
                break;
            }
        }

        //If no matching proposal found, throw an exception
        if (proposal == null) {
            throw new InternshipCreationException("No valid proposal found for student with ID " + student.getId());
        }

        //Check if proposal is signed by all parties involved and is active
        switch (proposal.getStatus()) {
            case SUBMITTED:
                throw new InternshipCreationException("Proposal for student with ID " + student.getId() + " has not yet been approved.");
            case APPROVED:
                throw new InternshipCreationException("Proposal for student with ID " + student.getId() + " has not yet been signed.");
            case REJECTED:
                throw new InternshipCreationException("Proposal for student with ID " + student.getId() + " has been rejected. Internship cannot be started.");
            case SIGNED_BY_INTERN:
                throw new InternshipCreationException("Proposal for student with ID " + student.getId() + " has not yet been signed by the client and committee member.");
            case SIGNED_BY_CLIENT:
                throw new InternshipCreationException("Proposal for student with ID " + student.getId() + " has not yet been signed by the committee member.");
            case SIGNED_BY_COMMITTEE_MEMBER:
                break;
            case FINALIZED:
                throw new InternshipCreationException("Proposal for student with ID " + student.getId() + " is finalized and no longer active.");
            default:
                throw new InternshipCreationException("Unknown proposal status for student with ID " + student.getId());
        }

        //Check if the student is already doing an internship
        List<Internship> internships = student.getInternships();
        if (!internships.isEmpty()) {
            for (Internship internship : internships) {
                if (internship.getInternshipProgress() == InternshipProgress.IN_PROGRESS) {
                    throw new InternshipCreationException("Student with ID " + student.getId() + " is already doing an internship.");
                }
            }
        }

        //Create a new internship based on the proposal
        Internship internship = new Internship(name, proposal.getDescription());
        internship.setSchoolId(student.getSchool().getId());
        student.addInternship(internship);

        return internship;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    public Internship getInternshipTask() {
        return internship;
    }

    public String getVacancyType() {
        return vacancyType;
    }

    public Date getStartInternship() {
        return startInternship;
    }

    public Date getFinishInternship() {
        return finishInternship;
    }

    public String getTrainingStructure() {
        return trainingStructure;
    }

    public String getCourse() {
        return course;
    }

    public String getHU_semester() {
        return HU_semester;
    }

    public String getICT_major() {
        return ICT_major;
    }

    public String getAcademic_year() {
        return academic_year;
    }

    public Internship getInternship() {
        return internship;
    }

    public List<String> getWork_days() {
        return work_days;
    }
}