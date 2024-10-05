package nl.hu.inno.hulp.internship_aprovement_proces.application.response;

public record ProposalResponse(
        Long proposalId,
        String title,
        String description,
        String status,
        Long studentId,
        String committeeMemberName,
        String clientName,

        Long vacancyId



) {

}
