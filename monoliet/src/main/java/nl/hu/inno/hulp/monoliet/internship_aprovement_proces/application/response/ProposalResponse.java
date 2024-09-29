package nl.hu.inno.hulp.monoliet.internship_aprovement_proces.application.response;

public record ProposalResponse(
        Long id,
        String title,
        String description,
        String status,
        String studentName,
        String committeeMemberName,
        String clientName,

        Long vacancyId,
        String vacancyName


) {

}
