package nl.hu.inno.hulp.internship_aprovement_proces.application.response;

import java.time.LocalDate;
import java.time.LocalTime;

public record ActivityResponse(
        String id,
        String studentId,
        LocalDate date,
        LocalTime time,
        String typeOfAction
) {

}
