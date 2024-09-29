package nl.hu.inno.hulp.progressOverview.data.dto;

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
