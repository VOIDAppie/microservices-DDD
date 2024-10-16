package nl.hu.inno.hulp.schoolactivities.data.cache;

import nl.hu.inno.hulp.schoolactivities.data.DTO.InternshipResponse;
import nl.hu.inno.hulp.schoolactivities.data.RestInternshipRepository;
import nl.hu.inno.hulp.schoolactivities.data.enums.Event;
import nl.hu.inno.hulp.schoolactivities.data.interfaces.InternshipRepository;
import nl.hu.inno.hulp.schoolactivities.domain.Internship;
import nl.hu.inno.hulp.schoolactivities.domain.Vacancy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Primary
@Component
public class CachedInternshipRepository implements InternshipRepository {

    private static final Logger logger = LoggerFactory.getLogger(CachedVacancyRepository.class);

    private final RestInternshipRepository internshipRepository;

    private List<Internship> cachedInternships = new ArrayList<>();

    private LocalDateTime lastUpdate = LocalDateTime.MIN;

    public CachedInternshipRepository(RestInternshipRepository internshipRepository) {
        this.internshipRepository = internshipRepository;
    }

    @Override
    public List<Internship> getAllInternships() {
        refresh();
        return this.cachedInternships;
    }

    public void refresh()
    {
        System.out.println("refresh van cacheinternshiprepo");
        if (LocalDateTime.now().isAfter(lastUpdate.plusSeconds(20)))
        {
            List<Internship> internships = internshipRepository.getAllInternships();
            if (!internships.isEmpty())
            {
                this.cachedInternships = internships;
                this.lastUpdate = LocalDateTime.now();
            }
        }
    }

    private record InternshipEventDTO(Event e, InternshipResponse internshipResponse){}

    private Internship eventDtoToInternship(InternshipEventDTO eventDTO)
    {
        return new Internship(
                eventDTO.internshipResponse.getId(),
                eventDTO.internshipResponse.getName(),
                eventDTO.internshipResponse.getDescription(),
                eventDTO.internshipResponse.getSchoolId(),
                eventDTO.internshipResponse.getStudentId()
        );
    }

    @RabbitListener(queues = "${rabbitmq.internship.queue.name}")
    public void handleInternshipEvent(InternshipEventDTO internshipEventDTO)
    {
        System.out.println("List of internships before: " + this.cachedInternships);
        logger.info("Received internship event: {}", internshipEventDTO.e());
        switch (internshipEventDTO.e())
        {
            case ADDED -> {
                this.cachedInternships.add(this.eventDtoToInternship(internshipEventDTO));
                logger.info("Internship added: {}", internshipEventDTO.internshipResponse.getId());
            }
            case DELETED -> {
                this.cachedInternships.remove(this.eventDtoToInternship(internshipEventDTO));
                logger.info("Internship deleted: {}", internshipEventDTO.internshipResponse.getId());
            }
            case UPDATED -> {
                this.cachedInternships.removeIf(i -> i.getId() == internshipEventDTO.internshipResponse.getId());
                this.cachedInternships.add(this.eventDtoToInternship(internshipEventDTO));
                logger.info("Internship updated: {}", internshipEventDTO.internshipResponse.getId());
            }
        }
        System.out.println("List of internships after: " + this.cachedInternships);

    }
}
