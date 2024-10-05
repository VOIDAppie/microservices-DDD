package nl.hu.inno.hulp.schoolactivities.application;

import jakarta.transaction.Transactional;
import nl.hu.inno.hulp.schoolactivities.application.DTO.response.DetailledInternshipsOfSchoolResponse;
import nl.hu.inno.hulp.schoolactivities.data.*;
import nl.hu.inno.hulp.schoolactivities.application.DTO.SchoolDTO;
import nl.hu.inno.hulp.schoolactivities.application.DTO.response.ActivityResponse;
import nl.hu.inno.hulp.schoolactivities.application.DTO.response.SchoolResponse;
import nl.hu.inno.hulp.schoolactivities.domain.*;
import nl.hu.inno.hulp.schoolactivities.domain.fakeEntities.FakeInternship;
import nl.hu.inno.hulp.schoolactivities.domain.fakeEntities.FakeInternshipCompany;
import nl.hu.inno.hulp.schoolactivities.domain.fakeEntities.FakeVacancy;
import nl.hu.inno.hulp.schoolactivities.exception.SchoolNotFoundException;
import nl.hu.inno.hulp.schoolactivities.presentation.Response.BillResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.stream.Collectors;

@Validated
@Service
@Transactional
public class SchoolService {

    private final SchoolRepository schoolRepository;

    private final RestFakeInternshipRepository restFakeInternshipRepository;

    private final RestFakeVacancyRepository restFakeVacancyRepository;

    private final StudentRepository studentRepository;

    private final RestFakeInternshipCompanyRepository restFakeInternshipCompanyRepository;

    @Autowired
    public SchoolService(SchoolRepository schoolRepository, RestFakeInternshipRepository restFakeInternshipRepository, RestFakeVacancyRepository restFakeVacancyRepository, StudentRepository studentRepository, RestFakeInternshipCompanyRepository restFakeInternshipCompanyRepository) {
        this.schoolRepository = schoolRepository;
        this.restFakeInternshipRepository = restFakeInternshipRepository;
        this.restFakeVacancyRepository = restFakeVacancyRepository;
        this.studentRepository = studentRepository;
        this.restFakeInternshipCompanyRepository = restFakeInternshipCompanyRepository;
    }

    public SchoolResponse createSchool(SchoolDTO dto) {
        Adress adress = new Adress(dto.streetName(), dto.streetNumber(), dto.city(), dto.country(), dto.postcode());
        School school = new School(dto.name(), adress);
        this.schoolRepository.save(school);
        return new SchoolResponse(school.getId(), school.getName(), school.getAdress());
    }

    public School privateGetSchool(Long id) {
        return this.schoolRepository.findById(id)
                .orElseThrow(() -> new SchoolNotFoundException(id));
    }

    public SchoolResponse getSchool(Long id) {
        School school = this.privateGetSchool(id);
        return new SchoolResponse(school.getId(), school.getName(), school.getAdress());
    }

    public SchoolResponse updateSchool(Long id, SchoolDTO dto) {
        School school = this.privateGetSchool(id);

        Adress adress = school.getAdress();
        adress = adress.newAdress(dto.streetName(), dto.streetNumber(), dto.city(), dto.country(), dto.postcode());

        school.updateSchool(dto.name(), adress);
        this.schoolRepository.save(school);
        return new SchoolResponse(school.getId(), school.getName(), school.getAdress());
    }

    public void deleteSchool(Long id) {
        School school = this.privateGetSchool(id);

        for (Student s: school.getStudents())
        {
            s.setSchool(null);
            studentRepository.save(s);
        }
        this.schoolRepository.delete(school);
    }

    public List<DetailledInternshipsOfSchoolResponse> getDetailledInternshipsOfSchool(Long schoolId)
    {
        List<FakeInternship> internships = this.getInternshipsOfSchool(schoolId);
        List<FakeVacancy> vacancies = restFakeVacancyRepository.getFilteredVacancies();
        List<FakeInternshipCompany> companies = restFakeInternshipCompanyRepository.getAllCompanies();


        return internships.stream()
                .flatMap(internship -> vacancies.stream()
                        .filter(vacancy -> vacancy.getInternshipId().equals(internship.getId()))
                        .flatMap(vacancy -> companies.stream()
                                .filter(company -> company.getVacancieIds().contains(vacancy.getId()))
                                .map(company -> {
                                    Long studentId = internship.getStudentId();
                                    String studentName = studentRepository.getById(studentId).getName();
                                    return new DetailledInternshipsOfSchoolResponse(
                                            internship.getId(),
                                            internship.getName(),
                                            internship.getDescription(),
                                            company.getId(),
                                            company.getName(),
                                            studentId,
                                            studentName,
                                            vacancy.getId(),
                                            vacancy.getName(),
                                            vacancy.getVacancyType()
                                    );
                                })
                        )
                )
                .collect(Collectors.toList());
    }

    public List<ActivityResponse> getActivitiesOfSchool(Long schoolId) {
        School school = this.privateGetSchool(schoolId);
        return school.getActivities().stream()
                .map(a -> new ActivityResponse(a.getId(), a.getStudent().getId(), a.getDate(), a.getTime(), a.getTypeOfAction()))
                .toList();
    }

    public BillResponse totalBillOfSchool(Long schoolId) {
        School school = this.privateGetSchool(schoolId);
        return this.mapToBillResponse(new Bill(school));

    }

    public int countInternships(Long id) {
        School school = privateGetSchool(id);
        List<FakeInternship> allInternships = restFakeInternshipRepository.getAllInternships();
        long count = allInternships.stream()
                .filter(internship -> internship.getSchoolId().equals(id))
                .count();
        return (int) count;
    }

    public List<FakeInternship> getInternshipsOfSchool(Long id) {
        List<FakeInternship> allInternships = restFakeInternshipRepository.getAllInternships();
        List<FakeInternship> internshipsOfSchool = allInternships.stream()
                .filter(internship -> internship.getSchoolId().equals(id))
                .toList();
        return internshipsOfSchool;
    }

    // afgekeken van ProposalService
    public BillResponse mapToBillResponse(Bill bill) {
        return new BillResponse(
                bill.getTotalAmount(),
                bill.getSchool().getId()
        );
    }

}
