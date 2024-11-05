package nl.hu.inno.hulp.schoolactivities.application.listeners.events;

import nl.hu.inno.hulp.schoolactivities.data.DTO.InternshipResponse;
import nl.hu.inno.hulp.schoolactivities.data.enums.Event;

public record InternshipEvent(Event e, InternshipResponse internshipResponse) {
}
