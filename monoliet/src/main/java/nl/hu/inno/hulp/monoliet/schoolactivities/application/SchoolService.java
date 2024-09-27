package nl.hu.inno.hulp.monoliet.schoolactivities.application;

import jakarta.transaction.Transactional;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.*;
import nl.hu.inno.hulp.monoliet.schoolactivities.data.SchoolRepository;
import nl.hu.inno.hulp.monoliet.schoolactivities.dto.SchoolDTO;
import nl.hu.inno.hulp.monoliet.schoolactivities.exception.SchoolNotFoundException;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.application.InternshipService;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.InternshipCompany;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.InternshipProgress;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.InternshipTask;
import nl.hu.inno.hulp.monoliet.schoolactivities.presentation.Response.BillResponse;
import nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.List;

@Validated
@Service
@Transactional
public class SchoolService {

    private final SchoolRepository schoolRepository;

    @Autowired
    public SchoolService(SchoolRepository schoolRepository) {
        this.schoolRepository = schoolRepository;
    }

    public School createSchool(SchoolDTO dto) {
        Adress adress = new Adress(dto.streetName(), dto.streetNumber(), dto.city(), dto.country(), dto.postcode());
        School school = new School(dto.name(), adress);
        return this.schoolRepository.save(school);
    }

    public School getSchool(Long id) {
        return this.schoolRepository.findById(id)
                .orElseThrow(() -> new SchoolNotFoundException(id));
    }

    public School updateSchool(Long id, SchoolDTO dto) {
        School school = this.getSchool(id);

        Adress adress = school.getAdress();
        adress.updateAdress(dto.streetName(), dto.streetNumber(), dto.city(), dto.country(), dto.postcode());

        school.updateSchool(dto.name(), adress);
        return this.schoolRepository.save(school);
    }

    public void deleteSchool(Long id) {
        School school = this.getSchool(id);

        this.schoolRepository.delete(school);
    }

    public List<Activity> getActivitiesOfSchool(Long schoolId) {
        School school = this.getSchool(schoolId);
        return school.getActivities();
    }

    public BillResponse totalBillOfSchool(Long schoolId) {
        School school = this.getSchool(schoolId);
        return this.mapToBillResponse(new Bill(school));

    }

    public int countInternships(Long id) {
        School school = this.getSchool(id);

        return school.countInternships();
    }

    public List<Stage> getInternshipsOfSchool(Long id) {
        School school = this.getSchool(id);

        return school.getStages();
    }


    //Pawel User Story
    public School addStageToStudent(Long studentId, Long stageId) {
        List<School> allSchools = getAllSchools();
        List<Student> allStudents = new ArrayList<>();

        for (School school : allSchools) {
            allStudents.addAll(school.getStudents());
        }

        List<Student> students = allStudents.stream()
                .filter(eachStudent -> (
                        eachStudent.getId().equals(studentId)
                        )).toList();
        Student student = students.get(0);

        List<InternshipCompany> allCompanies = InternshipService.getAllStageBedrijf();
        List<nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Stage> allInternships = new ArrayList<>();

        for (InternshipCompany internshipCompany : allCompanies) {
            allInternships.addAll(internshipCompany.getStages());
        }

        List<nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Stage> correctInternship = allInternships.stream()
                .filter(internship -> (
                        internship.getId().equals(stageId)
                )).toList();
        nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Stage internship = correctInternship.get(0);

        student.addStage(internship);

        return this.schoolRepository.save(student.getSchool());
    }

    public List<School> getAllSchools() {
        return this.schoolRepository.findAll();
    }

    public School updateFlowDescriptionStudent(
            Long studentId,
            Long stageId,
            String flowDescriptionStudent,
            String flowDescriptionAssessor,
            InternshipProgress internshipProgress
    ) {
        List<School> allSchools = getAllSchools();
        List<Student> allStudents = new ArrayList<>();

        for (School school : allSchools) {
            allStudents.addAll(school.getStudents());
        }

        List<Student> students = allStudents.stream()
                .filter(eachStudent -> (
                        eachStudent.getId().equals(studentId)
                )).toList();
        Student student = students.get(0);

        nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Stage stage = student.getStage(stageId);
        InternshipTask internshipTask = stage.getInternshipTask();

        internshipTask.setFlowDescriptionStudent(flowDescriptionStudent);
        internshipTask.setFlowDescriptionAssessor(flowDescriptionAssessor);
        internshipTask.setInternshipProgress(internshipProgress);

        return this.schoolRepository.save(student.getSchool());
    }

    public List<InternshipTask> getAllInternships(Long id) {
        List<School> allSchools = getAllSchools();
        List<Student> allStudents = new ArrayList<>();

        for (School school : allSchools) {
            allStudents.addAll(school.getStudents());
        }

        List<Student> students = allStudents.stream()
                .filter(eachStudent -> (
                        eachStudent.getId().equals(id)
                )).toList();
        Student student = students.get(0);

        List<InternshipTask> internshipTasks = new ArrayList<>();
        for (nl.hu.inno.hulp.monoliet.stagebedrijvencontactpersonenbeheren.domain.Stage stage : student.getStages()) {
            internshipTasks.add(stage.getInternshipTask());
        }

        return internshipTasks;
    }
    // afgekeken van ProposalService
    public BillResponse mapToBillResponse(Bill bill) {
        return new BillResponse(
                bill.getTotalAmount(),
                bill.getSchool().getId()
        );
    }

}
