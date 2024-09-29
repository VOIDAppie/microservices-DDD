package nl.hu.inno.hulp.monoliet.schoolactivities.application.DTO.response;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import nl.hu.inno.hulp.monoliet.schoolactivities.domain.School;

public record StudentResponse(

        Long id,
        String name,
        String email,
        Long schoolId

) {
}
