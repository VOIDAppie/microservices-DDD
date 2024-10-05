package nl.hu.inno.hulp.schoolactivities.application.DTO.response;

public record DetailledInternshipsOfSchoolResponse(

        long internshipId,
        String nameOfInternship,
        String description,
        long companyId,
        String companyName,
        long studentId,
        String studentName,
        long setUpByVacancyId,
        String vacancyName,
        String vacancyType

) { }
