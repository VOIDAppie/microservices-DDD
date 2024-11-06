//package nl.hu.inno.hulp.schoolactivities.data.cache;
//
//import nl.hu.inno.hulp.schoolactivities.data.DTO.InternshipCompanyResponse;
//import nl.hu.inno.hulp.schoolactivities.data.RestInternshipInternshipCompanyRepository;
//import nl.hu.inno.hulp.schoolactivities.data.enums.Event;
//import nl.hu.inno.hulp.schoolactivities.data.interfaces.InternshipCompanyRepository;
//import nl.hu.inno.hulp.schoolactivities.domain.InternshipCompany;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.amqp.rabbit.annotation.RabbitListener;
//import org.springframework.context.annotation.Primary;
//import org.springframework.stereotype.Component;
//
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.List;
//
//@Primary
//@Component
//public class CachedInternshipCompanyRepository implements InternshipCompanyRepository {
//
//    private static final Logger logger = LoggerFactory.getLogger(CachedVacancyRepository.class);
//
//    private final RestInternshipInternshipCompanyRepository internshipCompanyRepository;
//
//    private List<InternshipCompany> cachedInternshipCompanies = new ArrayList<>();
//
//    private LocalDateTime lastUpdate = LocalDateTime.MIN;
//
//    public CachedInternshipCompanyRepository(RestInternshipInternshipCompanyRepository internshipCompanyRepository) {
//        this.internshipCompanyRepository = internshipCompanyRepository;
//    }
//
//    @Override
//    public List<InternshipCompany> getAllCompanies() {
//        refresh();
//        return this.cachedInternshipCompanies;
//    }
//
//    public void refresh()
//    {
//        if (LocalDateTime.now().isAfter(lastUpdate.plusSeconds(20)))
//        {
//            List<InternshipCompany> internshipCompanies = internshipCompanyRepository.getAllCompanies();
//            if (!internshipCompanies.isEmpty())
//            {
//                this.cachedInternshipCompanies = internshipCompanies;
//                this.lastUpdate = LocalDateTime.now();
//            }
//        }
//    }
//
//    private record InternshipCompanyEventDTO(Event e, InternshipCompanyResponse internshipCompanyResponse){}
//
//    private InternshipCompany eventDtoToInternshipCompany(InternshipCompanyEventDTO eventDTO)
//    {
//        return new InternshipCompany(
//                eventDTO.internshipCompanyResponse.getId(),
//                eventDTO.internshipCompanyResponse.getName(),
//                eventDTO.internshipCompanyResponse.getVacancieIds());
//    }
//
//    @RabbitListener(queues = "${rabbitmq.internshipcompany.queue.name}")
//    public void handleInternshipCompanyEvent(InternshipCompanyEventDTO internshipCompanyEventDTO)
//    {
//        System.out.println("List of internshipcompanies before: " + this.cachedInternshipCompanies);
//        logger.info("Received internshipcompany event: {}", internshipCompanyEventDTO.e());
//        switch (internshipCompanyEventDTO.e()) {
//            case ADDED -> {
//                this.cachedInternshipCompanies.add(this.eventDtoToInternshipCompany(internshipCompanyEventDTO));
//                System.out.println(internshipCompanyEventDTO.internshipCompanyResponse.getId()  + "" + internshipCompanyEventDTO.internshipCompanyResponse.getName());
//                logger.info("InternshipCompany added: {}", internshipCompanyEventDTO.internshipCompanyResponse.getId());
//            }
//            case DELETED -> {
//                this.cachedInternshipCompanies.removeIf(v -> v.getId() == internshipCompanyEventDTO.internshipCompanyResponse.getId());
//                logger.info("InternshipCompany deleted: {}", internshipCompanyEventDTO.internshipCompanyResponse.getId());
//            }
//            case UPDATED -> {
//                this.cachedInternshipCompanies.removeIf(v -> v.getId() == internshipCompanyEventDTO.internshipCompanyResponse.getId());
//                this.cachedInternshipCompanies.add(this.eventDtoToInternshipCompany(internshipCompanyEventDTO));
//                logger.info("InternshipCompany updated: {}", internshipCompanyEventDTO.internshipCompanyResponse.getId());
//            }
//        }
//        System.out.println("List of internshipcompanies after: " + this.cachedInternshipCompanies);
//
//    }
//}
