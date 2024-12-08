//package nl.hu.inno.hulp.schoolactivities.data;
//
//import nl.hu.inno.hulp.schoolactivities.application.DTO.response.DetailledInternshipsOfSchoolResponse;
//import nl.hu.inno.hulp.schoolactivities.data.interfaces.InternshipCompanyRepository;
//import nl.hu.inno.hulp.schoolactivities.data.interfaces.InternshipRepository;
//import nl.hu.inno.hulp.schoolactivities.data.interfaces.StudentRepository;
//import nl.hu.inno.hulp.schoolactivities.data.interfaces.VacancyRepository;
//import nl.hu.inno.hulp.schoolactivities.domain.Internship;
//import nl.hu.inno.hulp.schoolactivities.domain.InternshipCompany;
//import nl.hu.inno.hulp.schoolactivities.domain.Vacancy;
//import org.springframework.context.annotation.Primary;
//import org.springframework.stereotype.Component;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
////@Primary
//@Component
//public class Repository implements InternshipRepository {
//
//    private final InternshipRepository restInternshipRepository;
//    private final VacancyRepository restVacancyRepository;
//    private final InternshipCompanyRepository restInternshipCompanyRepository;
//    private final StudentRepository studentRepository;
//
//    public Repository(InternshipRepository restInternshipRepository, VacancyRepository restVacancyRepository, InternshipCompanyRepository restInternshipCompanyRepository, StudentRepository studentRepository) {
//        this.restInternshipRepository = restInternshipRepository;
//        this.restVacancyRepository = restVacancyRepository;
//        this.restInternshipCompanyRepository = restInternshipCompanyRepository;
//        this.studentRepository = studentRepository;
//    }
//
//    @Override
//    public List<DetailledInternshipsOfSchoolResponse> getDetailledInternshipsOfSchool(Long schoolId) {
//        List<Internship> internships = restInternshipRepository.getAllInternships();
//        List<Vacancy> vacancies = restVacancyRepository.getFilteredVacancies();
//        List<InternshipCompany> companies = restInternshipCompanyRepository.getAllCompanies();
//
//        System.out.println("TESTTSS");
//
//        return internships.stream()
//                .flatMap(internship -> vacancies.stream()
//                        .filter(vacancy -> vacancy.getInternshipId().equals(internship.getId()))
//                        .flatMap(vacancy -> companies.stream()
//                                .filter(company -> company.getVacancieIds().contains(vacancy.getId()))
//                                .map(company -> {
//                                    Long studentId = internship.getStudentId();
//                                    String studentName = studentRepository.getById(studentId).getName();
//                                    return new DetailledInternshipsOfSchoolResponse(
//                                            internship.getId(),
//                                            internship.getName(),
//                                            internship.getDescription(),
//                                            company.getId(),
//                                            company.getName(),
//                                            studentId,
//                                            studentName,
//                                            vacancy.getId(),
//                                            vacancy.getName(),
//                                            vacancy.getVacancyType()
//                                    );
//                                })
//                        )
//                )
//                .collect(Collectors.toList());
//    }
//
//    @Override
//    public List<Internship> getAllInternshipsForSchool(Long schoolId) {
//        return null;
//    }
//}
