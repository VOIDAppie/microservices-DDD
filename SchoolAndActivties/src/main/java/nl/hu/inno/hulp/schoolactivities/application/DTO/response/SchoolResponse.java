package nl.hu.inno.hulp.schoolactivities.application.DTO.response;


import nl.hu.inno.hulp.schoolactivities.domain.valueObjects.Adress;

public record SchoolResponse(

        String id,

        String name,

        Adress adress
) {
}
