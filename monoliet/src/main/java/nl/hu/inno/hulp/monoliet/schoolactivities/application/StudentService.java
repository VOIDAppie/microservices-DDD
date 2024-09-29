package nl.hu.inno.hulp.monoliet.schoolactivities.application;

import jakarta.transaction.Transactional;
import nl.hu.inno.hulp.monoliet.schoolactivities.application.DTO.StudentDTO;
import nl.hu.inno.hulp.monoliet.schoolactivities.data.StudentRepository;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.School;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Student;
import nl.hu.inno.hulp.monoliet.schoolactivities.exception.StudentNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

@Validated
@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;

    private final SchoolService schoolService;

    @Autowired
    public StudentService(StudentRepository studentRepository, SchoolService schoolService) {
        this.studentRepository = studentRepository;
        this.schoolService = schoolService;
    }

    public Student createStudent(StudentDTO dto) {
        School school = schoolService.getSchool(dto.schoolId());
        Student student = new Student(dto.name(), dto.email(), school);
        return this.studentRepository.save(student);
    }

    public Student getStudent(Long id) {
        return this.studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public Student updateStudent(Long id, StudentDTO dto) {
        Student student = this.getStudent(id);
        School school = schoolService.getSchool(dto.schoolId());
        student.updateStudent(dto.name(), dto.email(), school);
        return this.studentRepository.save(student);
    }

    public void deleteStudent(Long id) {
        Student student = this.getStudent(id);

        this.studentRepository.delete(student);
    }

}
