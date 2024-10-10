package nl.hu.inno.hulp.internship_aprovement_proces.application.response;

public record ProposalResponse(
        Long proposalId,
        String title,
        String description,
        String status,
        String studentName,
        String committeeMemberName,
        String clientName,

        Long vacancyId,


        String vacancyTitle) {

}
