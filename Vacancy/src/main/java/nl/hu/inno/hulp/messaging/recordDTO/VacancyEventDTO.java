package nl.hu.inno.hulp.messaging.recordDTO;

import nl.hu.inno.hulp.application.DTO.responses.VacancyResponse;
import nl.hu.inno.hulp.messaging.Event;

public record VacancyEventDTO(Event e, VacancyResponse vacancyResponse) {
}
