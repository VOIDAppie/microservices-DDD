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
//        return cachedProposals.stream()
//                .map(p -> new ProposalDTO(p.getVacancyId(), p.getStudentName(), p.getDescription(), p.getStatus()))
//                .collect(Collectors.toList());
        return null;
    }

    public void refresh() {
        logger.info("Refresh method called: {}", "-");
        if (LocalDateTime.now().isAfter(lastUpdate.plusSeconds(100))) {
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


    private enum Event {ADDED, DELETED, UPDATED}

    private record proposalEventDTO(Event e, ProposalDTO proposalDTO) {

    }

    private Proposal eventToProposalClass(proposalEventDTO proposalEventDTO) {
        return new Proposal(
                proposalEventDTO.proposalDTO.getVacancyId(),
                proposalEventDTO.proposalDTO.getStudentName(),
                proposalEventDTO.proposalDTO.getDescription(),
                proposalEventDTO.proposalDTO.getStatus()
        );
    }

    @RabbitListener(queues = "${rabbitmq.proposal.queue.name}")
    public void handleStudentEvent(proposalEventDTO proposalEventDTO) {
        logger.info("Received student event: {}", proposalEventDTO.e());
        switch (proposalEventDTO.e()) {
            case ADDED -> {
                this.cachedProposals.add(this.eventToProposalClass(proposalEventDTO));
                logger.info("Student added: {}", proposalEventDTO.proposalDTO.getProposalId());
            }
            case DELETED -> {
                this.cachedProposals.removeIf(p -> Objects.equals(p.getDescription(), proposalEventDTO.proposalDTO.getDescription()));
                logger.info("Student deleted: {}", proposalEventDTO.proposalDTO.getProposalId());
            }
            case UPDATED -> {
                this.cachedProposals.removeIf(p -> Objects.equals(p.getDescription(), proposalEventDTO.proposalDTO.getDescription()));
                this.cachedProposals.add(this.eventToProposalClass(proposalEventDTO));
                logger.info("Student updated: {}", proposalEventDTO.proposalDTO.getProposalId());
            }
        }
    }
}
