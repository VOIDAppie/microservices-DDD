package nl.hu.inno.hulp.monoliet.schoolactivities.application.DTO.response;

import jakarta.persistence.Embedded;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.Adress;

public record SchoolResponse(

        Long id,

        String name,

        Adress adress
) {
}
