package nl.hu.inno.hulp.schoolactivities.application.DTO.response;

import java.time.LocalDate;
import java.time.LocalTime;

public record ActivityResponse(
        Long id,

        Long studentId,

        LocalDate date,

        LocalTime time,

        String typeOfAction
) {
}
