package nl.hu.inno.hulp.messaging.recordDTO;

import nl.hu.inno.hulp.application.DTO.responses.InternshipResponse;
import nl.hu.inno.hulp.messaging.Event;

public record InternshipEventDTO(Event e, InternshipResponse internshipResponse) {
}
