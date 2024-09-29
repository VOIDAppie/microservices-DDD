package nl.hu.inno.hulp.internship_aprovement_proces.domain.fake_entities;

import java.time.LocalDate;
import java.time.LocalTime;

public record FakeActivityResponse(
        Long id,
        Long StudentId,
        LocalDate date,
        LocalTime time,
        String typeOfAction
) {

}
