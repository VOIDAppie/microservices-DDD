package nl.hu.inno.hulp.schoolactivities.data;

import nl.hu.inno.hulp.schoolactivities.data.DTO.VacancyResponse;
import nl.hu.inno.hulp.schoolactivities.data.interfaces.VacancyRepository;
import nl.hu.inno.hulp.schoolactivities.domain.Vacancy;
import org.springframework.amqp.rabbit.annotation.RabbitListener;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class CachedVacancyRepository implements VacancyRepository
{

    private final RestVacancyRepository vacancyRepository;

    private List<Vacancy> cachedVacancies = new ArrayList<>();

    private LocalDateTime lastUpdate = LocalDateTime.MIN;

    public CachedVacancyRepository(RestVacancyRepository vacancyRepository) {
        this.vacancyRepository = vacancyRepository;
    }

    @Override
    public List<Vacancy> getFilteredVacancies() {
        refresh();
        return this.cachedVacancies;
    }

    public void refresh()
    {
        if (LocalDateTime.now().isAfter(lastUpdate.plusMinutes(10)))
        {
            this.cachedVacancies = vacancyRepository.getFilteredVacancies();
            this.lastUpdate = LocalDateTime.now();
        }
    }

    private enum Event { ADDED, DELETED, UPDATED }
    private record VacancyEventDTO(Event e, VacancyResponse vacancyResponse){}

    @RabbitListener(queues = "${rabbitmq.vacancy.queue.name}")
    public void handleVacancyEvent(VacancyEventDTO vacancyEventDTO)
    {
        switch (vacancyEventDTO.e())
        {
            case ADDED -> this.cachedVacancies.add(new Vacancy(
                    vacancyEventDTO.vacancyResponse.getId(),
                    vacancyEventDTO.vacancyResponse.getName(),
                    vacancyEventDTO.vacancyResponse.getVacancyType(),
                    vacancyEventDTO.vacancyResponse.getStartInternship(),
                    vacancyEventDTO.vacancyResponse.getFinishInternship(),
                    vacancyEventDTO.vacancyResponse.getTrainingStructure(),
                    vacancyEventDTO.vacancyResponse.getCourse(),
                    vacancyEventDTO.vacancyResponse.getHU_semester(),
                    vacancyEventDTO.vacancyResponse.getICT_major(),
                    vacancyEventDTO.vacancyResponse.getAcademic_year(),
                    vacancyEventDTO.vacancyResponse.getInternshipId()
            ));
            case DELETED -> this.cachedVacancies.removeIf(v -> v.getId() == vacancyEventDTO.vacancyResponse.getId());
            case UPDATED -> {
                this.cachedVacancies.removeIf(v -> v.getId() == vacancyEventDTO.vacancyResponse.getId());
                this.cachedVacancies.add(new Vacancy(
                        vacancyEventDTO.vacancyResponse.getId(),
                        vacancyEventDTO.vacancyResponse.getName(),
                        vacancyEventDTO.vacancyResponse.getVacancyType(),
                        vacancyEventDTO.vacancyResponse.getStartInternship(),
                        vacancyEventDTO.vacancyResponse.getFinishInternship(),
                        vacancyEventDTO.vacancyResponse.getTrainingStructure(),
                        vacancyEventDTO.vacancyResponse.getCourse(),
                        vacancyEventDTO.vacancyResponse.getHU_semester(),
                        vacancyEventDTO.vacancyResponse.getICT_major(),
                        vacancyEventDTO.vacancyResponse.getAcademic_year(),
                        vacancyEventDTO.vacancyResponse.getInternshipId()
                ));
            }
        }
    }
}
