package nl.hu.inno.hulp.schoolactivities.application;

import jakarta.transaction.Transactional;
import nl.hu.inno.hulp.schoolactivities.application.DTO.StudentDTO;
import nl.hu.inno.hulp.schoolactivities.application.DTO.response.StudentResponse;
import nl.hu.inno.hulp.schoolactivities.data.interfaces.StudentRepository;
import nl.hu.inno.hulp.schoolactivities.domain.School;
import nl.hu.inno.hulp.schoolactivities.domain.Student;
import nl.hu.inno.hulp.schoolactivities.exception.StudentNotFoundException;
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

    public StudentResponse createStudent(StudentDTO dto) {
        School school = schoolService.privateGetSchool(dto.schoolId());
        Student student = new Student(dto.name(), dto.email(), school);
        this.studentRepository.save(student);
        return new StudentResponse(student.getId(), student.getName(), student.getEmail(), school.getId());
    }

    public Student privateGetStudent(Long id) {
        return this.studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }


    public StudentResponse getStudent(Long id) {
        Student student = this.privateGetStudent(id);
        Long schoolId = (student.getSchool() != null) ? student.getSchool().getId() : null;
        return new StudentResponse(student.getId(), student.getName(), student.getEmail(), schoolId);
    }

    public StudentResponse updateStudent(Long id, StudentDTO dto) {
        Student student = this.privateGetStudent(id);
        School school = schoolService.privateGetSchool(dto.schoolId());
        student.updateStudent(dto.name(), dto.email(), school);
        this.studentRepository.save(student);
        return new StudentResponse(student.getId(), student.getName(), student.getEmail(), student.getSchool().getId());
    }

    public void deleteStudent(Long id) {
        Student student = this.privateGetStudent(id);
        this.studentRepository.delete(student);
    }
}
