package nl.hu.inno.hulp.schoolactivities.application.DTO.response;

import jakarta.persistence.Id;

public record InternshipResponse(
        Long id,
         String name,
         String description,

         Long schoolId,

         Long studentId
) {
}
