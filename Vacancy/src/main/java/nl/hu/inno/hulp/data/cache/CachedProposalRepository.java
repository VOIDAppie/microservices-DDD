package nl.hu.inno.hulp.data.cache;
import nl.hu.inno.hulp.data.cache.eventDTO.ProposalEventDTO;
import nl.hu.inno.hulp.data.readOnly.DTO.ProposalDTO;
import nl.hu.inno.hulp.data.readOnly.DTO.StudentDTO;
import nl.hu.inno.hulp.data.readOnly.RestReadOnlyProposalRepository;
import nl.hu.inno.hulp.data.readOnly.RestReadOnlyStudentRepository;
import nl.hu.inno.hulp.data.readOnly.interfaces.ReadOnlyProposalRepository;
import nl.hu.inno.hulp.data.readOnly.interfaces.ReadOnlyStudentRepository;
import nl.hu.inno.hulp.domain.Proposal;
import nl.hu.inno.hulp.domain.Student;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Primary
@Component
public class CachedProposalRepository implements ReadOnlyProposalRepository {

    private static final Logger logger = LoggerFactory.getLogger(CachedStudentRepository.class);

    private final RestReadOnlyProposalRepository readOnlyProposalRepository;

    private List<Proposal> cachedProposals;

    private LocalDateTime lastUpdate = LocalDateTime.MIN;

    public CachedProposalRepository(RestReadOnlyProposalRepository readOnlyProposalRepository) {
        this.readOnlyProposalRepository = readOnlyProposalRepository;
    }

    @Override
    public List<ProposalDTO> findAll() {
        refresh();
        return cachedProposals;
    }

    public void refresh() {
        logger.info("Refresh method called: {}", "-");
        if (LocalDateTime.now().isAfter(lastUpdate.plusSeconds(100))){
            List<ProposalDTO> proposalDTOs = readOnlyProposalRepository.findAll();
            List<Proposal> proposals = proposalDTOs.stream()
                    .map(p -> new Proposal(
                            p.getVacancyId(),
                            p.getStudentName(),
                            p.getDescription(),
                            p.getStatus()
                    )).toList();
            cachedProposals.addAll(proposals);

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
                this.cachedProposals.add(this.eventToStudentClass(studentEventDTO));
                logger.info("Student added: {}", studentEventDTO.studentDTO.getId());
            }
            case DELETED -> {
                this.cachedProposals.removeIf(s -> Objects.equals(s.getId(), studentEventDTO.studentDTO.getId()));
                logger.info("Student deleted: {}", studentEventDTO.studentDTO.getId());
            }
            case UPDATED -> {
                this.cachedProposals.removeIf(s -> Objects.equals(s.getId(), studentEventDTO.studentDTO.getId()));
                this.cachedProposals.add(this.eventToStudentClass(studentEventDTO));
                logger.info("Student updated: {}", studentEventDTO.studentDTO.getId());
            }
        }
    }
