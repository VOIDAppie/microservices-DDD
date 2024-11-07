//package nl.hu.inno.hulp.schoolactivities.data.cache;
//
//import nl.hu.inno.hulp.schoolactivities.data.DTO.VacancyResponse;
//import nl.hu.inno.hulp.schoolactivities.data.RestVacancyRepository;
//import nl.hu.inno.hulp.schoolactivities.data.enums.Event;
//import nl.hu.inno.hulp.schoolactivities.data.interfaces.VacancyRepository;
//import nl.hu.inno.hulp.schoolactivities.domain.Vacancy;
//import org.slf4j.LoggerFactory;
//import org.springframework.amqp.rabbit.annotation.RabbitListener;
//
//import java.time.LocalDateTime;
//import java.time.LocalTime;
//import java.util.ArrayList;
//import java.util.List;
//import org.slf4j.Logger;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.Primary;
//import org.springframework.stereotype.Component;
//
//@Primary
//@Component
//public class CachedVacancyRepository implements VacancyRepository
//{
//
//    private static final Logger logger = LoggerFactory.getLogger(CachedVacancyRepository.class);
//
//    private final RestVacancyRepository vacancyRepository;
//
//    private List<Vacancy> cachedVacancies = new ArrayList<>();
//
//    private LocalDateTime lastUpdate = LocalDateTime.MIN;
//
//    public CachedVacancyRepository(RestVacancyRepository vacancyRepository) {
//        this.vacancyRepository = vacancyRepository;
//    }
//
//    @Override
//    public List<Vacancy> getFilteredVacancies() {
//        refresh();
//        return this.cachedVacancies;
//    }
//
//    public void refresh()
//    {
//        if (LocalDateTime.now().isAfter(lastUpdate.plusSeconds(20)))
//        {
//            List<Vacancy> vacancies = vacancyRepository.getFilteredVacancies();
//            if (!vacancies.isEmpty())
//            {
//                this.cachedVacancies = vacancies;
//                this.lastUpdate = LocalDateTime.now();
//            }
//        }
//    }
//
////    private enum Event { ADDED, DELETED, UPDATED }
//    private record VacancyEventDTO(Event e, VacancyResponse vacancyResponse){}
//
//    private Vacancy eventDtoToVacancy(VacancyEventDTO eventDTO)
//    {
//        return new Vacancy(
//                eventDTO.vacancyResponse.getId(),
//                eventDTO.vacancyResponse.getName(),
//                eventDTO.vacancyResponse.getVacancyType(),
//                eventDTO.vacancyResponse.getStartInternship(),
//                eventDTO.vacancyResponse.getFinishInternship(),
//                eventDTO.vacancyResponse.getTrainingStructure(),
//                eventDTO.vacancyResponse.getCourse(),
//                eventDTO.vacancyResponse.getHU_semester(),
//                eventDTO.vacancyResponse.getICT_major(),
//                eventDTO.vacancyResponse.getAcademic_year(),
//                eventDTO.vacancyResponse.getInternshipId());
//    }
//
//    @RabbitListener(queues = "${rabbitmq.vacancy.queue.name}")
//    public void handleVacancyEvent(VacancyEventDTO vacancyEventDTO) {
//        System.out.println("List of vacancies before: " + this.cachedVacancies);
//        logger.info("Received vacancy event: {}", vacancyEventDTO.e());
//        switch (vacancyEventDTO.e()) {
//            case ADDED -> {
//                this.cachedVacancies.add(this.eventDtoToVacancy(vacancyEventDTO));
//                logger.info("Vacancy added: {}", vacancyEventDTO.vacancyResponse.getId());
//            }
//            case DELETED -> {
//                this.cachedVacancies.removeIf(v -> v.getId() == vacancyEventDTO.vacancyResponse.getId());
//                logger.info("Vacancy deleted: {}", vacancyEventDTO.vacancyResponse.getId());
//            }
//            case UPDATED -> {
//                this.cachedVacancies.removeIf(v -> v.getId() == vacancyEventDTO.vacancyResponse.getId());
//                this.cachedVacancies.add(this.eventDtoToVacancy(vacancyEventDTO));
//                logger.info("Vacancy updated: {}", vacancyEventDTO.vacancyResponse.getId());
//            }
//        }
//        System.out.println("List of vacancies after: " + this.cachedVacancies);
//    }
//}
