package nl.hu.inno.hulp.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import nl.hu.inno.hulp.domain.exceptions.InternshipCreationException;


import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Vacancy {
    @JsonProperty("_id")
    private String id;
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
    private List<String> work_days;

    public Vacancy(String name, String vacancyType, Date startInternship,
                   Date finishInternship, String trainingStructure, String course,
                   String HU_semester, String ICT_major, String academic_year, List<String> work_days) {
        this.id = UUID.randomUUID().toString();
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

    public Vacancy(String id, String name, String vacancyType, Date startInternship,
                   Date finishInternship, String trainingStructure, String course,
                   String HU_semester, String ICT_major, String academic_year, List<String> work_days) {
        this.id = id;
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

    protected Vacancy() {
        this.id = UUID.randomUUID().toString();
    }

    public Internship createInternship(Student student, List<Proposal> allProposals) throws InternshipCreationException {

        //Check if Vacancy has an already active internship
        checkInternshipStatus();

        //Find out if the proposal exists with the studentId and vacancyId
        Proposal proposal = findCorrectProposal(allProposals, student);

        //Check if proposal is signed by all parties involved and is active
        checkProposalStatus(proposal, student.getId());

        //Check if the student is already doing an internship
        checkForActiveInternship(student);

        //Create and return new internship based on the proposal
        this.internship = new Internship(name, student.getId(), student.getSchoolId(), proposal.getDescription());

        return this.internship;
    }

    private void checkInternshipStatus() throws InternshipCreationException {
        if (!(this.internship == null)) {
            if (this.internship.getInternshipProgress() == InternshipProgress.IN_PROGRESS) {
                throw new InternshipCreationException("Current vacancy has an already active internship");
            }
        }
    }

    public void checkForActiveInternship(Student student) throws InternshipCreationException {
        List<Internship> internships = student.getInternships();
        if (internships != null) {
            if (!internships.isEmpty()) {
                for (Internship internship : internships) {
                    if (internship.getInternshipProgress() == InternshipProgress.IN_PROGRESS) {
                        throw new InternshipCreationException("Student with ID " + student.getId() + " is already doing an internship.");
                    }
                }
            }
        }
    }

    public void checkProposalStatus(Proposal proposal, String studentId) throws InternshipCreationException {
        switch (proposal.getStatus()) {
            case SUBMITTED:
                throw new InternshipCreationException("Proposal for student with ID " + studentId + " has not yet been approved.");
            case APPROVED:
                throw new InternshipCreationException("Proposal for student with ID " + studentId + " has not yet been signed.");
            case REJECTED:
                throw new InternshipCreationException("Proposal for student with ID " + studentId + " has been rejected. Internship cannot be started.");
            case SIGNED_BY_INTERN:
                throw new InternshipCreationException("Proposal for student with ID " + studentId + " has not yet been signed by the client and committee member.");
            case SIGNED_BY_CLIENT:
                throw new InternshipCreationException("Proposal for student with ID " + studentId + " has not yet been signed by the committee member.");
            case SIGNED_BY_COMMITTEE_MEMBER:
                break;
            case FINALIZED:
                throw new InternshipCreationException("Proposal for student with ID " + studentId + " is finalized and no longer active.");
            default:
                throw new InternshipCreationException("Unknown proposal status for student with ID " + studentId);
        }
    }

    public Proposal findCorrectProposal(List<Proposal> proposals, Student student) throws InternshipCreationException {

        for (Proposal possibleProposal : proposals) {
            if (possibleProposal.getStudentName().equals(student.getName())
                    && (possibleProposal.getVacancyId()).equals(id))
            {
               return possibleProposal;
            } else {
                throw new InternshipCreationException("No valid proposal found for student with ID " + student.getId());
            }
        }
        return null;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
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

    public List<String> getWork_days() {
        return work_days;
    }

    public Internship getInternship() {
        return internship;
    }

    public void setInternship(Internship internship) {
        this.internship = internship;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vacancy vacancy = (Vacancy) o;
        return Objects.equals(name, vacancy.name) &&
                Objects.equals(vacancyType, vacancy.vacancyType) &&
                Objects.equals(startInternship, vacancy.startInternship) &&
                Objects.equals(finishInternship, vacancy.finishInternship) &&
                Objects.equals(trainingStructure, vacancy.trainingStructure) &&
                Objects.equals(course, vacancy.course) &&
                Objects.equals(HU_semester, vacancy.HU_semester) &&
                Objects.equals(ICT_major, vacancy.ICT_major) &&
                Objects.equals(academic_year, vacancy.academic_year);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, vacancyType, startInternship, finishInternship, trainingStructure, course, HU_semester, ICT_major, academic_year);
    }
}