package nl.hu.inno.hulp.schoolactivities.application;

import jakarta.transaction.Transactional;
import nl.hu.inno.hulp.schoolactivities.application.DTO.StudentRequest;
import nl.hu.inno.hulp.schoolactivities.application.DTO.response.ActivityResponse;
import nl.hu.inno.hulp.schoolactivities.application.DTO.response.StudentResponse;
import nl.hu.inno.hulp.schoolactivities.data.interfaces.ActivityRepository;
import nl.hu.inno.hulp.schoolactivities.data.interfaces.StudentRepository;
import nl.hu.inno.hulp.schoolactivities.domain.Activity;
import nl.hu.inno.hulp.schoolactivities.domain.School;
import nl.hu.inno.hulp.schoolactivities.domain.Student;
import nl.hu.inno.hulp.schoolactivities.exception.StudentNotFoundException;
import nl.hu.inno.hulp.schoolactivities.presentation.dto.StudentEventDTO;
import nl.hu.inno.hulp.schoolactivities.presentation.enums.Event;
import nl.hu.inno.hulp.schoolactivities.presentation.rabbitmq_producers.RabbitMQStudentProducer;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.stream.Collectors;

@Validated
@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;

    private final SchoolService schoolService;

    private final ActivityRepository activityRepository;

    private final RabbitMQStudentProducer rabbitMQStudentProducer;

    public StudentService(StudentRepository studentRepository, SchoolService schoolService, ActivityRepository activityRepository, RabbitMQStudentProducer rabbitMQStudentProducer) {
        this.studentRepository = studentRepository;
        this.schoolService = schoolService;
        this.activityRepository = activityRepository;
        this.rabbitMQStudentProducer = rabbitMQStudentProducer;
    }

    public StudentResponse createStudent(StudentRequest dto) {
        School school = schoolService.privateGetSchool(dto.schoolId());
        Student student = new Student(dto.name(), dto.email());
        this.studentRepository.save(student);
        StudentResponse studentResponse = new StudentResponse(student.getId(), student.getName(), student.getEmail(), school.getId());
        this.rabbitMQStudentProducer.createdStudent(new StudentEventDTO(Event.ADDED, studentResponse));
        return studentResponse;
    }

    public Student privateGetStudent(String id) {
        return this.studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }


    public StudentResponse getStudent(String id) {
        Student student = this.privateGetStudent(id);
//        String schoolId = (student.getSchool() != null) ? student.getSchool().getId() : null;
        return new StudentResponse(student.getId(), student.getName(), student.getEmail(), null);
    }

    public StudentResponse updateStudent(String id, StudentRequest dto) {
        Student student = this.privateGetStudent(id);
        School school = schoolService.privateGetSchool(dto.schoolId());
        student.updateStudent(dto.name(), dto.email());
        this.studentRepository.save(student);
        StudentResponse studentResponse = new StudentResponse(student.getId(), student.getName(), student.getEmail(), school.getId());
        this.rabbitMQStudentProducer.createdStudent(new StudentEventDTO(Event.UPDATED, studentResponse));
        return studentResponse;
    }

    public void deleteStudent(String id) {
        Student student = this.privateGetStudent(id);
        String studentId = student.getId();
        this.studentRepository.delete(student);
        StudentResponse studentResponse = new StudentResponse(student.getId(), student.getName(), student.getEmail(), studentId);
        this.rabbitMQStudentProducer.createdStudent(new StudentEventDTO(Event.ADDED, studentResponse));
    }

    public List<ActivityResponse> getStudentActivities(String id) {
        Student student = this.privateGetStudent(id);
        List<Activity> activities = this.activityRepository.findActivitiesByStudent(student);
        return activities.stream()
            .map(activity ->
                new ActivityResponse(
                        activity.getId(),
                        activity.getStudent().getId(),
                        activity.getDate(),
                        activity.getTime(),
                        activity.getTypeOfAction()

                )).collect(Collectors.toList());
}
}
