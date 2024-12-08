package nl.hu.inno.hulp.internship_aprovement_proces.application.response;

public record ProposalResponse(
        String proposalId,
        String title,
        String description,
        String status,
        String studentName,
        String committeeMemberName,
        String clientName,

        String vacancyId,


        String vacancyTitle) {

}
