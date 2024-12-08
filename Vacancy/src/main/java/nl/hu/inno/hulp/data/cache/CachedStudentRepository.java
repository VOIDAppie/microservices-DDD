package nl.hu.inno.hulp.data.cache;

import nl.hu.inno.hulp.data.readOnly.DTO.StudentDTO;
import nl.hu.inno.hulp.data.readOnly.RestReadOnlyStudentRepository;
import nl.hu.inno.hulp.data.readOnly.interfaces.ReadOnlyStudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


@Primary
@Component
public class CachedStudentRepository implements ReadOnlyStudentRepository {

    private static final Logger logger = LoggerFactory.getLogger(CachedStudentRepository.class);

    private final RestReadOnlyStudentRepository readOnlyStudentRepository;

    private List<StudentDTO> cachedStudents = new ArrayList<>();

    private LocalDateTime lastUpdate = LocalDateTime.MIN;

    public CachedStudentRepository(RestReadOnlyStudentRepository readOnlyStudentRepository) {
        this.readOnlyStudentRepository = readOnlyStudentRepository;
    }

    @Override
    public StudentDTO findStudentById(String studentId) {
        System.out.println("dit zijn de studenten" + cachedStudents);
        refresh(studentId);
        if(cachedStudents != null) {
            for (StudentDTO studentDTO : cachedStudents) {
                if (Objects.equals(studentDTO.getId(), studentId)) {
                    return studentDTO;
                }
            }
        }
        return null;
    }

    public void refresh(String studentId) {
        logger.info("Refresh method called: {}", "-");
        if (LocalDateTime.now().isAfter(lastUpdate.plusSeconds(5))){
            StudentDTO studentDTO = readOnlyStudentRepository.findStudentById(studentId);
            if (studentDTO != null) {
                this.cachedStudents.add(studentDTO);
            }
            this.lastUpdate = LocalDateTime.now();
            logger.info("Refresh method called readOnlyStudentRepository: {}", "-");
        }
    }

    private enum Event { ADDED, DELETED, UPDATED }

    private record studentEventDTO(Event e, StudentDTO studentResponse) {}

    private StudentDTO eventToStudentClass(studentEventDTO studentEventDTO) {
        return studentEventDTO.studentResponse;
    }


    @RabbitListener(queues = "${rabbitmq.student.queue.name}")
    public void handleStudentEvent(studentEventDTO studentEventDTO) {
            logger.info("Received student event: {}", studentEventDTO.e());
            switch (studentEventDTO.e()) {
                case ADDED -> {
                    this.cachedStudents.add(this.eventToStudentClass(studentEventDTO));
                    logger.info("Student added: {}", studentEventDTO.studentResponse.getId());
                }
                case DELETED -> {
                    this.cachedStudents.removeIf(s -> Objects.equals(s.getId(), studentEventDTO.studentResponse.getId()));
                    logger.info("Student deleted: {}", studentEventDTO.studentResponse.getId());
                }
                case UPDATED -> {
                    this.cachedStudents.removeIf(s -> Objects.equals(s.getId(), studentEventDTO.studentResponse.getId()));
                    this.cachedStudents.add(this.eventToStudentClass(studentEventDTO));
                    logger.info("Student updated: {}", studentEventDTO.studentResponse.getId());
                }
            }
    }
}
