package nl.hu.inno.hulp.schoolactivities.application.DTO.response;

public record DetailledInternshipsOfSchoolResponse(

        long internshipId,
        String name,
        long companyId,
        long studentId,
        long setUpByVacancyId

) { }
