package nl.hu.inno.hulp.data.cache;

import nl.hu.inno.hulp.data.readOnly.DTO.StudentDTO;
import nl.hu.inno.hulp.data.readOnly.RestReadOnlyStudentRepository;
import nl.hu.inno.hulp.data.readOnly.interfaces.ReadOnlyStudentRepository;
import nl.hu.inno.hulp.domain.Student;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;


@Primary
@Component
public class CachedStudentRepository implements ReadOnlyStudentRepository {

    private static final Logger logger = LoggerFactory.getLogger(CachedStudentRepository.class);

    private final RestReadOnlyStudentRepository readOnlyStudentRepository;

    private List<Student> cachedStudents;

    private LocalDateTime lastUpdate = LocalDateTime.MIN;

    public CachedStudentRepository(RestReadOnlyStudentRepository readOnlyStudentRepository) {
        this.readOnlyStudentRepository = readOnlyStudentRepository;
    }

    @Override
    public StudentDTO findStudentById(Long studentId) {
        return null;
    }

    public void refresh(Long studentId) {
        logger.info("Refresh method called: {}", "-");
        if (LocalDateTime.now().isAfter(lastUpdate.plusSeconds(100))){
            StudentDTO studentDTO = readOnlyStudentRepository.findStudentById(studentId);
            this.cachedStudents.add(
                    new Student(
                    studentDTO.getId(),
                    studentDTO.getName(),
                    studentDTO.getSchoolId(),
                    null
                    )
            );
            this.lastUpdate = LocalDateTime.now();
            logger.info("Refresh method called readOnlyStudentRepository: {}", "-");
        }
    }

    private enum Event { ADDED, DELETED, UPDATED }

    private record studentEventDTO(Event e, StudentDTO studentDTO) {

    }

    private Student eventToStudentClass(studentEventDTO studentEventDTO) {
        return new Student(
                studentEventDTO.studentDTO.getId(),
                studentEventDTO.studentDTO.getName(),
                studentEventDTO.studentDTO.getSchoolId(),
                null
        );
    }

    @RabbitListener(queues = "${rabbitmq.student.queue.name}")
    public void handleStudentEvent(studentEventDTO studentEventDTO) {
        logger.info("Received student event: {}", studentEventDTO.e());
        switch (studentEventDTO.e()){
            case ADDED -> {
                this.cachedStudents.add(this.eventToStudentClass(studentEventDTO));
                logger.info("Student added: {}", studentEventDTO.studentDTO.getId());
            }
            case DELETED -> {
                this.cachedStudents.removeIf(s -> Objects.equals(s.getId(), studentEventDTO.studentDTO.getId()));
                logger.info("Student deleted: {}", studentEventDTO.studentDTO.getId());
            }
            case UPDATED -> {
                this.cachedStudents.removeIf(s -> Objects.equals(s.getId(), studentEventDTO.studentDTO.getId()));
                this.cachedStudents.add(this.eventToStudentClass(studentEventDTO));
                logger.info("Student updated: {}", studentEventDTO.studentDTO.getId());
            }
        }
    }
}
