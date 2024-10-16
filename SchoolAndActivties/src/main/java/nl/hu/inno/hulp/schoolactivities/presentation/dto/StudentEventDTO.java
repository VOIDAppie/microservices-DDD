package nl.hu.inno.hulp.schoolactivities.presentation.dto;

import nl.hu.inno.hulp.schoolactivities.application.DTO.response.StudentResponse;
import nl.hu.inno.hulp.schoolactivities.presentation.enums.Event;

public record StudentEventDTO(
        Event e,
        StudentResponse studentResponse
) {
}
