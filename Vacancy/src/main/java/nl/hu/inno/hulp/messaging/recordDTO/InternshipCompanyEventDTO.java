package nl.hu.inno.hulp.messaging.recordDTO;

import nl.hu.inno.hulp.application.DTO.responses.InternshipCompanyResponse;
import nl.hu.inno.hulp.messaging.Event;

public record InternshipCompanyEventDTO(Event e, InternshipCompanyResponse internshipCompanyResponse) {
}
