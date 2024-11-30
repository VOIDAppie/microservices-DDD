package nl.hu.inno.hulp.schoolactivities.application;

import jakarta.transaction.Transactional;
import nl.hu.inno.hulp.schoolactivities.application.DTO.response.DetailledInternshipsOfSchoolResponse;
import nl.hu.inno.hulp.schoolactivities.application.DTO.SchoolDTO;
import nl.hu.inno.hulp.schoolactivities.application.DTO.response.ActivityResponse;
import nl.hu.inno.hulp.schoolactivities.application.DTO.response.InternshipResponse;
import nl.hu.inno.hulp.schoolactivities.application.DTO.response.SchoolResponse;
import nl.hu.inno.hulp.schoolactivities.data.interfaces.SchoolRepository;
import nl.hu.inno.hulp.schoolactivities.data.interfaces.StudentRepository;
import nl.hu.inno.hulp.schoolactivities.domain.*;
import nl.hu.inno.hulp.schoolactivities.exception.SchoolNotFoundException;
import nl.hu.inno.hulp.schoolactivities.presentation.Response.BillResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import nl.hu.inno.hulp.schoolactivities.data.interfaces.*;

import java.util.List;
import java.util.stream.Collectors;

@Validated
@Service
@Transactional
public class SchoolService {

    private final SchoolRepository schoolRepository;

    private final InternshipRepository internshipRepository;

    private final VacancyRepository vacancyRepository;

    private final StudentRepository studentRepository;

    private final InternshipCompanyRepository internshipCompanyRepository;

    @Autowired
    public SchoolService(SchoolRepository schoolRepository, InternshipRepository internshipRepository, VacancyRepository vacancyRepository, StudentRepository studentRepository, InternshipCompanyRepository internshipCompanyRepository) {
        this.schoolRepository = schoolRepository;
        this.internshipRepository = internshipRepository;
        this.vacancyRepository = vacancyRepository;
        this.studentRepository = studentRepository;
        this.internshipCompanyRepository = internshipCompanyRepository;
    }

    public SchoolResponse createSchool(SchoolDTO dto) {
        Adress adress = new Adress(dto.streetName(), dto.streetNumber(), dto.city(), dto.country(), dto.postcode());
        School school = new School(dto.name(), adress);
        this.schoolRepository.save(school);
        return new SchoolResponse(school.getId(), school.getName(), school.getAdress());
    }

    public School privateGetSchool(String id) {
        return this.schoolRepository.findById(id)
                .orElseThrow(() -> new SchoolNotFoundException(id));
    }

    public SchoolResponse getSchool(String id) {
        School school = this.privateGetSchool(id);
        return new SchoolResponse(school.getId(), school.getName(), school.getAdress());
    }

    public SchoolResponse updateSchool(String id, SchoolDTO dto) {
        School school = this.privateGetSchool(id);

        Adress adress = school.getAdress();
        adress = adress.newAdress(dto.streetName(), dto.streetNumber(), dto.city(), dto.country(), dto.postcode());

        school.updateSchool(dto.name(), adress);
        this.schoolRepository.save(school);
        return new SchoolResponse(school.getId(), school.getName(), school.getAdress());
    }

    public void deleteSchool(String id) {
        School school = this.privateGetSchool(id);

        for (Student s: school.getStudents())
        {
            s.setSchool(null);
            studentRepository.save(s);
        }
        this.schoolRepository.delete(school);
    }

    public List<DetailledInternshipsOfSchoolResponse> getDetailledInternshipsOfSchool(String schoolId)
    {
        List<Internship> internships = internshipRepository.getAllInternshipsForSchool(schoolId);
        List<Long> internshipIds = internships.stream().map(Internship::getId).collect(Collectors.toList());

        List<Vacancy> vacancies = vacancyRepository.getVanciesForInternships(internshipIds);
        List<Long> vacancyIds = vacancies.stream().map(Vacancy::getId).collect(Collectors.toList());

        List<InternshipCompany> companies = internshipCompanyRepository.getCompaniesForVacancies(vacancyIds);

        return internships.stream()
                .flatMap(internship -> vacancies.stream()
                        .filter(vacancy -> vacancy.getInternshipId().equals(internship.getId()))
                        .flatMap(vacancy -> companies.stream()
                                .filter(company -> company.getVacancieIds().contains(vacancy.getId()))
                                .map(company -> {
                                    String studentId = internship.getStudentId();
                                    String studentName = studentRepository.findById(studentId).get().getName();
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

    public List<ActivityResponse> getActivitiesOfSchool(String schoolId) {
        School school = this.privateGetSchool(schoolId);
        return school.getActivities().stream()
                .map(a -> new ActivityResponse(a.getId(), a.getStudent().getId(), a.getDate(), a.getTime(), a.getTypeOfAction()))
                .toList();
    }

    public BillResponse totalBillOfSchool(String schoolId) {
        School school = this.privateGetSchool(schoolId);
        return this.mapToBillResponse(new Bill(school));

    }

    public int countInternships(String id) {
//        School school = privateGetSchool(id);
        List<Internship> allInternships = internshipRepository.getAllInternshipsForSchool(id);
        long count = allInternships.stream()
                .filter(internship -> internship.getSchoolId().equals(id))
                .count();
        return (int) count;
    }

    private List<Internship> privateGetInternshipsOfSchool(String id) {
        List<Internship> allInternships = internshipRepository.getAllInternshipsForSchool(id);
        return allInternships.stream()
                .filter(internship -> internship.getSchoolId().equals(id))
                .toList();
    }
    public List<InternshipResponse> getInternshipsOfSchool(String id) {
        List<Internship> allInternships = internshipRepository.getAllInternshipsForSchool(id);
        return allInternships.stream()
                .filter(internship -> internship.getSchoolId().equals(id))
                .map(internship -> new InternshipResponse(
                        internship.getId(),
                        internship.getName(),
                        internship.getDescription(),
                        internship.getSchoolId(),
                        internship.getStudentId()
                ))
                .toList();
    }


    // afgekeken van ProposalService
    public BillResponse mapToBillResponse(Bill bill) {
        return new BillResponse(
                bill.getTotalAmount(),
                bill.getSchool().getId()
        );
    }

}
