package nl.hu.inno.hulp.schoolactivities.application.DTO.response;

public record DetailledInternshipsOfSchoolResponse(

        String internshipId,
        String nameOfInternship,
        String description,
        String companyId,
        String companyName,
        String studentId,
        String studentName,
        String setUpByVacancyId,
        String vacancyName,
        String vacancyType

) { }
