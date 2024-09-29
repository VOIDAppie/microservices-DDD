package nl.hu.inno.hulp.schoolactivities.application.DTO.response;

public record StudentResponse(

        Long id,
        String name,
        String email,
        Long schoolId

) {
}
